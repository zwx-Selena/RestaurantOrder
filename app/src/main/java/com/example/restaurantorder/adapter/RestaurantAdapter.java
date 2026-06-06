package com.example.restaurantorder.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.restaurantorder.R;
import com.example.restaurantorder.model.Restaurant;

import java.util.List;

public class RestaurantAdapter extends RecyclerView.Adapter<RestaurantAdapter.RestaurantViewHolder> {

    private Context context;
    private List<Restaurant> restaurantList;
    private OnItemClickListener onItemClickListener;

    // 点击事件接口
    public interface OnItemClickListener {
        void onItemClick(Restaurant restaurant);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.onItemClickListener = listener;
    }

    public RestaurantAdapter(Context context, List<Restaurant> restaurantList) {
        this.context = context;
        this.restaurantList = restaurantList;
    }

    @NonNull
    @Override
    public RestaurantViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_restaurant, parent, false);
        return new RestaurantViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RestaurantViewHolder holder, int position) {
        Restaurant restaurant = restaurantList.get(position);

        Glide.with(context)
                .load(restaurant.getImageResId())
                .placeholder(R.drawable.ic_launcher_background)
                .into(holder.ivRestaurant);

        holder.tvName.setText(restaurant.getName());
        holder.tvDescription.setText(restaurant.getDescription());
        holder.tvRating.setText(String.valueOf(restaurant.getRating()));
        holder.tvSales.setText("月售" + restaurant.getMonthlySales() + "单");
        holder.tvDeliveryTime.setText(restaurant.getDeliveryTime());

        // 设置整个item的点击事件
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (onItemClickListener != null) {
                    onItemClickListener.onItemClick(restaurant);
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return restaurantList.size();
    }

    static class RestaurantViewHolder extends RecyclerView.ViewHolder {
        ImageView ivRestaurant;
        TextView tvName;
        TextView tvDescription;
        TextView tvRating;
        TextView tvSales;
        TextView tvDeliveryTime;

        public RestaurantViewHolder(@NonNull View itemView) {
            super(itemView);
            ivRestaurant = itemView.findViewById(R.id.iv_restaurant);
            tvName = itemView.findViewById(R.id.tv_name);
            tvDescription = itemView.findViewById(R.id.tv_description);
            tvRating = itemView.findViewById(R.id.tv_rating);
            tvSales = itemView.findViewById(R.id.tv_sales);
            tvDeliveryTime = itemView.findViewById(R.id.tv_delivery_time);
        }
    }
}