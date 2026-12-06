package si.mojglas.navigationshowcaseapp.adapter;

import android.app.AlertDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import si.mojglas.navigationshowcaseapp.AddEditActivity;
import si.mojglas.navigationshowcaseapp.DetailActivity;
import si.mojglas.navigationshowcaseapp.R;
import si.mojglas.navigationshowcaseapp.model.TechItem;
import si.mojglas.navigationshowcaseapp.storage.TechItemStorage;
import si.mojglas.navigationshowcaseapp.utils.FavoriteManager;

public class ItemAdapter extends RecyclerView.Adapter<ItemAdapter.ItemViewHolder> {

    private List<TechItem> itemList;
    private List<TechItem> originalList;
    private Context context;

    public ItemAdapter(Context context, List<TechItem> itemList) {
        this.context = context;
        this.itemList = new ArrayList<>(itemList);
        this.originalList = new ArrayList<>(itemList);
    }

    @NonNull
    @Override
    public ItemViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_tech, parent, false);

        return new ItemViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ItemViewHolder holder,
            int position) {

        TechItem item = itemList.get(position);

        holder.txtTitle.setText(item.getTitle());
        holder.txtDescription.setText(item.getDescription());
        holder.imgIcon.setImageResource(item.getIcon());

        // Velikost pisave
        SharedPreferences preferences = context.getSharedPreferences(
                "UserNavigationSettings",
                Context.MODE_PRIVATE
        );

        String fontSize = preferences.getString("font_size", "medium");

        if (fontSize.equals("small")) {
            holder.txtTitle.setTextSize(16);
            holder.txtDescription.setTextSize(12);
        } else if (fontSize.equals("large")) {
            holder.txtTitle.setTextSize(22);
            holder.txtDescription.setTextSize(17);
        } else {
            holder.txtTitle.setTextSize(18);
            holder.txtDescription.setTextSize(14);
        }

        // Klik odpre podrobnosti
        holder.itemView.setOnClickListener(v -> {

            Intent intent = new Intent(context, DetailActivity.class);

            intent.putExtra("title", item.getTitle());
            intent.putExtra("originalTitle", item.getOriginalTitle());
            intent.putExtra("subtitle", item.getSubtitle());
            intent.putExtra("description", item.getDescription());
            intent.putExtra("category", item.getCategory());
            intent.putExtra("extraInfo", item.getExtraInfo());
            intent.putExtra("icon", item.getIcon());

            context.startActivity(intent);
        });

        // Kontekstni meni
        holder.itemView.setOnCreateContextMenuListener((menu, v, menuInfo) -> {

            MenuInflater inflater = new MenuInflater(context);
            inflater.inflate(R.menu.context_menu, menu);

            FavoriteManager favoriteManager =
                    new FavoriteManager(context);

            MenuItem favoriteMenuItem =
                    menu.findItem(R.id.context_favorite);

            if (favoriteManager.isFavorite(item.getTitle())) {
                favoriteMenuItem.setTitle("Odstrani iz priljubljenih");
            } else {
                favoriteMenuItem.setTitle("Dodaj med priljubljene");
            }

            // UREJANJE
            menu.findItem(R.id.context_edit).setOnMenuItemClickListener(menuItem -> {

                Intent intent = new Intent(context, AddEditActivity.class);

                intent.putExtra("edit_mode", true);
                intent.putExtra("title", item.getTitle());
                intent.putExtra("originalTitle", item.getOriginalTitle());
                intent.putExtra("subtitle", item.getSubtitle());
                intent.putExtra("description", item.getDescription());
                intent.putExtra("category", item.getCategory());
                intent.putExtra("extraInfo", item.getExtraInfo());
                intent.putExtra("icon", item.getIcon());

                context.startActivity(intent);

                return true;
            });

            // BRISANJE
            menu.findItem(R.id.context_delete).setOnMenuItemClickListener(menuItem -> {

                if (!jeUporabniskiElement(item)) {
                    prikaziSporocilo("Začetnih elementov ni mogoče izbrisati.");
                    return true;
                }

                new AlertDialog.Builder(context)
                        .setTitle("Izbriši tehnologijo")
                        .setMessage("Ali res želiš izbrisati " + item.getTitle() + "?")
                        .setNegativeButton("Prekliči", null)
                        .setPositiveButton("Izbriši", (dialog, which) -> {

                            TechItemStorage.deleteItem(
                                    context,
                                    item.getOriginalTitle()
                            );

                            int currentPosition =
                                    holder.getBindingAdapterPosition();

                            if (currentPosition != RecyclerView.NO_POSITION) {

                                itemList.remove(currentPosition);
                                originalList.remove(item);

                                notifyItemRemoved(currentPosition);
                            }

                            // Odstranimo tudi iz priljubljenih
                            favoriteManager.removeFavorite(
                                    item.getOriginalTitle()
                            );

                            prikaziSporocilo("Tehnologija je izbrisana.");
                        })
                        .show();

                return true;
            });

            // PRILJUBLJENI
            menu.findItem(R.id.context_favorite).setOnMenuItemClickListener(menuItem -> {

                if (favoriteManager.isFavorite(item.getTitle())) {

                    favoriteManager.removeFavorite(
                            item.getOriginalTitle()
                    );

                    prikaziSporocilo("Odstranjeno iz priljubljenih.");

                } else {

                    favoriteManager.addFavorite(item);

                    prikaziSporocilo("Dodano med priljubljene.");
                }

                return true;
            });

            // DELJENJE
            menu.findItem(R.id.context_share).setOnMenuItemClickListener(menuItem -> {

                String shareText =
                        item.getTitle() + "\n\n" +
                                item.getDescription();

                Intent shareIntent = new Intent(Intent.ACTION_SEND);
                shareIntent.setType("text/plain");
                shareIntent.putExtra(Intent.EXTRA_TEXT, shareText);

                context.startActivity(
                        Intent.createChooser(shareIntent, "Deli tehnologijo")
                );

                return true;
            });

            // KOPIRANJE
            menu.findItem(R.id.context_copy).setOnMenuItemClickListener(menuItem -> {

                ClipboardManager clipboard =
                        (ClipboardManager) context.getSystemService(
                                Context.CLIPBOARD_SERVICE
                        );

                String copyText =
                        item.getTitle() + "\n" +
                                item.getDescription();

                ClipData clip = ClipData.newPlainText(
                        "Tehnologija",
                        copyText
                );

                clipboard.setPrimaryClip(clip);

                prikaziSporocilo("Podatki so kopirani.");

                return true;
            });
        });
    }

    // Preverimo, ali je element uporabniško dodan
    private boolean jeUporabniskiElement(TechItem item) {

        String[] defaultTitles = {
                "Procesor (CPU)",
                "Grafična kartica (GPU)",
                "Delovni pomnilnik (RAM)",
                "Trdi disk (HDD)",
                "SSD disk",
                "Java",
                "Python",
                "C++",
                "JavaScript",
                "Kotlin",
                "Windows 11",
                "Linux",
                "Android",
                "macOS",
                "Ubuntu"
        };

        String originalTitle = item.getOriginalTitle();

        for (String defaultTitle : defaultTitles) {

            if (defaultTitle.equals(originalTitle)) {
                return false;
            }
        }

        return true;
    }

    private void prikaziSporocilo(String message) {
        Toast.makeText(
                context,
                message,
                Toast.LENGTH_SHORT
        ).show();
    }

    @Override
    public int getItemCount() {
        return itemList.size();
    }

    public void updateList(List<TechItem> newList) {

        itemList.clear();
        itemList.addAll(newList);

        originalList.clear();
        originalList.addAll(newList);

        notifyDataSetChanged();
    }

    public void resetList() {
        itemList.clear();
        itemList.addAll(originalList);
        notifyDataSetChanged();
    }

    public void refreshList() {
        notifyDataSetChanged();
    }

    public static class ItemViewHolder extends RecyclerView.ViewHolder {

        ImageView imgIcon;
        TextView txtTitle;
        TextView txtDescription;

        public ItemViewHolder(@NonNull View itemView) {
            super(itemView);

            imgIcon = itemView.findViewById(R.id.imgTechIcon);
            txtTitle = itemView.findViewById(R.id.txtTechTitle);
            txtDescription = itemView.findViewById(R.id.txtTechDescription);
        }
    }
}
