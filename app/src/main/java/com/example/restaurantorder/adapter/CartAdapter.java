package com.example.restaurantorder.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.restaurantorder.R;
import com.example.restaurantorder.model.Food;

import java.util.List;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.CartViewHolder> {

    private Context context;
    private List<Food> cartList;

    // 新增：总价变化监听器接口
    public interface OnTotalPriceChangedListener {
        void onTotalPriceChanged(double totalPrice);
    }

    private OnTotalPriceChangedListener listener; // 监听器实例

    public CartAdapter(Context context) {
        this.context = context;
    }

    public void setData(List<Food> cartList) {
        this.cartList = cartList;
        notifyDataSetChanged();
    }

    // 新增：设置监听器的方法
    public void setOnTotalPriceChangedListener(OnTotalPriceChangedListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public CartViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_cart, parent, false);
        return new CartViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CartViewHolder holder, int position) {
        Food food = cartList.get(position);

        Glide.with(context)
                .load(food.getImageResId())
                .placeholder(R.drawable.ic_launcher_background)
                .into(holder.ivFood);

        holder.tvName.setText(food.getName());
        holder.tvPrice.setText(String.format("¥%.2f", food.getPrice()));
        holder.tvCount.setText(String.valueOf(food.getCount()));

        // 减号按钮
        holder.ivMinus.setOnClickListener(v -> {
            if (food.getCount() > 1) {
                food.setCount(food.getCount() - 1);
            } else {
                cartList.remove(position);
            }
            notifyDataSetChanged();
            // 通知监听器总价发生了变化
            if (listener != null) {
                double total = 0;
                for (Food f : cartList) {
                    total += f.getPrice() * f.getCount();
                }
                listener.onTotalPriceChanged(total);
            }
        });

        // 加号按钮
        holder.ivAdd.setOnClickListener(v -> {
            food.setCount(food.getCount() + 1);
            notifyDataSetChanged();
            // 通知监听器总价发生了变化
            if (listener != null) {
                double total = 0;
                for (Food f : cartList) {
                    total += f.getPrice() * f.getCount();
                }
                listener.onTotalPriceChanged(total);
            }
        });

        // 删除按钮
        holder.ivDelete.setOnClickListener(v -> {
            cartList.remove(position);
            notifyDataSetChanged();
            // 通知监听器总价发生了变化
            if (listener != null) {
                double total = 0;
                for (Food f : cartList) {
                    total += f.getPrice() * f.getCount();
                }
                listener.onTotalPriceChanged(total);
            }
        });
    }

    @Override
    public int getItemCount() {
        return cartList == null ? 0 : cartList.size();
    }

    static class CartViewHolder extends RecyclerView.ViewHolder {
        ImageView ivFood;
        TextView tvName;
        TextView tvPrice;
        ImageView ivMinus;
        TextView tvCount;
        ImageView ivAdd;
        ImageView ivDelete;

        public CartViewHolder(@NonNull View itemView) {
            super(itemView);
            ivFood = itemView.findViewById(R.id.iv_food);
            tvName = itemView.findViewById(R.id.tv_name);
            tvPrice = itemView.findViewById(R.id.tv_price);
            ivMinus = itemView.findViewById(R.id.iv_minus);
            tvCount = itemView.findViewById(R.id.tv_count);
            ivAdd = itemView.findViewById(R.id.iv_add);
            ivDelete = itemView.findViewById(R.id.iv_delete);
        }
    }
}