package si.mojglas.navigationshowcaseapp.adapter;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import si.mojglas.navigationshowcaseapp.DetailActivity;
import si.mojglas.navigationshowcaseapp.R;
import si.mojglas.navigationshowcaseapp.model.TechItem;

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

        // Prikaz podatkov tehnologije
        holder.txtTitle.setText(item.getTitle());
        holder.txtDescription.setText(item.getDescription());
        holder.imgIcon.setImageResource(item.getIcon());

        // Preberemo shranjeno velikost pisave
        SharedPreferences preferences = context.getSharedPreferences(
                "UserNavigationSettings",
                Context.MODE_PRIVATE
        );

        String fontSize = preferences.getString(
                "font_size",
                "medium"
        );

        // Nastavimo velikost naslova in opisa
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

        // Klik na element odpre podrobnosti
        holder.itemView.setOnClickListener(v -> {

            Intent intent = new Intent(context, DetailActivity.class);

            intent.putExtra("title", item.getTitle());
            intent.putExtra("description", item.getDescription());
            intent.putExtra("icon", item.getIcon());

            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return itemList.size();
    }

    // Posodobitev seznama po iskanju
    public void updateList(List<TechItem> newList) {

        itemList.clear();

        itemList.addAll(newList);

        notifyDataSetChanged();
    }

    // Ponastavitev na vse elemente
    public void resetList() {

        itemList.clear();

        itemList.addAll(originalList);

        notifyDataSetChanged();
    }

    // Osvežitev prikaza elementov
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
