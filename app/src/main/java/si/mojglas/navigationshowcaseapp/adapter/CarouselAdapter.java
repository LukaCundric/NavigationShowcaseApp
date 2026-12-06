package si.mojglas.navigationshowcaseapp.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import si.mojglas.navigationshowcaseapp.DetailActivity;
import si.mojglas.navigationshowcaseapp.R;
import si.mojglas.navigationshowcaseapp.model.TechItem;

public class CarouselAdapter extends RecyclerView.Adapter<CarouselAdapter.CarouselViewHolder> {

    private final Context context;
    private final List<TechItem> itemList;

    public CarouselAdapter(Context context, List<TechItem> itemList) {
        this.context = context;
        this.itemList = itemList;
    }

    @NonNull
    @Override
    public CarouselViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_carousel, parent, false);

        return new CarouselViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull CarouselViewHolder holder,
            int position) {

        TechItem item = itemList.get(position);

        holder.txtTitle.setText(item.getTitle());
        holder.txtDescription.setText(item.getDescription());
        holder.imgIcon.setImageResource(item.getIcon());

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
    }

    @Override
    public int getItemCount() {
        return itemList.size();
    }

    public static class CarouselViewHolder extends RecyclerView.ViewHolder {

        ImageView imgIcon;
        TextView txtTitle;
        TextView txtDescription;

        public CarouselViewHolder(@NonNull View itemView) {
            super(itemView);

            imgIcon = itemView.findViewById(R.id.imgCarouselIcon);
            txtTitle = itemView.findViewById(R.id.txtCarouselTitle);
            txtDescription = itemView.findViewById(R.id.txtCarouselDescription);
        }
    }
}
