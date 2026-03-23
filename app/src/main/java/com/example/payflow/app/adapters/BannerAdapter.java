package com.example.payflow.app.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.payflow.R;
import com.example.payflow.app.models.BannerItem;
import java.util.List;

public class BannerAdapter extends RecyclerView.Adapter<BannerAdapter.BannerViewHolder> {

    private final List<BannerItem> items;

    public BannerAdapter(List<BannerItem> items) {
        this.items = items;
    }

    @NonNull
    @Override
    public BannerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_banner_slide, parent, false);
        return new BannerViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull BannerViewHolder holder, int position) {
        BannerItem item = items.get(position);
        // backgroundColor is actually a drawable resource id (e.g. R.drawable.bg_banner1)
        holder.bannerRoot.setBackgroundResource(item.backgroundColor);
        holder.bannerTag.setText(item.tag);
        holder.bannerTitle.setText(item.title);
        holder.bannerSub.setText(item.subtitle);
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class BannerViewHolder extends RecyclerView.ViewHolder {
        LinearLayout bannerRoot;
        TextView bannerTag, bannerTitle, bannerSub;

        BannerViewHolder(@NonNull View itemView) {
            super(itemView);
            bannerRoot = itemView.findViewById(R.id.bannerRoot);
            bannerTag = itemView.findViewById(R.id.bannerTag);
            bannerTitle = itemView.findViewById(R.id.bannerTitle);
            bannerSub = itemView.findViewById(R.id.bannerSub);
        }
    }
}
