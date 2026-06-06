package com.example.restaurantorder.adapter;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.restaurantorder.DataManager;
import com.example.restaurantorder.R;
import com.example.restaurantorder.model.Food;
import com.example.restaurantorder.model.Order;
import com.example.restaurantorder.model.Restaurant;

import java.util.List;

public class OrderAdapter extends RecyclerView.Adapter<OrderAdapter.OrderViewHolder> {

    private Context context;
    private List<Order> orderList;

    public OrderAdapter(Context context, List<Order> orderList) {
        this.context = context;
        this.orderList = orderList;
    }

    @NonNull
    @Override
    public OrderViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_order, parent, false);
        return new OrderViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull OrderViewHolder holder, int position) {
        Order order = orderList.get(position);

        // 基础信息显示
        holder.tvOrderId.setText("订单号：" + order.getOrderId());
        holder.tvCreateTime.setText(order.getCreateTime());
        holder.tvStatus.setText(order.getStatus());
        holder.tvTotalPrice.setText("¥" + String.format("%.2f", order.getTotalPrice()));

        // 显示餐馆名称
        if (order.getRestaurantName() != null && !order.getRestaurantName().isEmpty()) {
            holder.tvRestaurantName.setText(order.getRestaurantName());
            holder.tvRestaurantName.setVisibility(View.VISIBLE);
        } else {
            holder.tvRestaurantName.setVisibility(View.GONE);
        }

        // 拼接菜品名称（列表显示用）
        StringBuilder foodNames = new StringBuilder();
        for (Food food : order.getFoodList()) {
            foodNames.append(food.getName())
                    .append(" x").append(food.getCount())
                    .append("、");
        }
        if (foodNames.length() > 0) {
            foodNames.deleteCharAt(foodNames.length()-1);
        }
        holder.tvFoods.setText(foodNames.toString());

        // 核心：点击弹出详情弹窗（不跳转页面）
        holder.itemView.setOnClickListener(v -> showOrderDetailDialog(order));
    }

    /**
     * 显示订单详情弹窗（完整信息展示）
     */
    private void showOrderDetailDialog(Order order) {
        View dialogView = LayoutInflater.from(context).inflate(R.layout.dialog_order_detail, null);

        // 初始化弹窗视图
        ImageView ivRestaurant = dialogView.findViewById(R.id.iv_restaurant);
        TextView tvRestaurantName = dialogView.findViewById(R.id.tv_restaurant_name);
        TextView tvRestaurantDesc = dialogView.findViewById(R.id.tv_restaurant_desc);
        TextView tvOrderId = dialogView.findViewById(R.id.tv_order_id);
        TextView tvCreateTime = dialogView.findViewById(R.id.tv_create_time);
        TextView tvStatus = dialogView.findViewById(R.id.tv_status);
        LinearLayout llFoodList = dialogView.findViewById(R.id.ll_food_list);
        TextView tvFoodTotal = dialogView.findViewById(R.id.tv_food_total);
        TextView tvTotalPrice = dialogView.findViewById(R.id.tv_total_price);

        // 设置餐馆信息
        Restaurant restaurant = null;
        if (order.getRestaurantId() > 0) {
            restaurant = DataManager.getInstance(context).getRestaurantById(order.getRestaurantId());
        }

        if (restaurant != null) {
            ivRestaurant.setImageResource(restaurant.getImageResId());
            tvRestaurantName.setText(restaurant.getName());
            tvRestaurantDesc.setText(restaurant.getDescription());
        } else if (order.getRestaurantName() != null && !order.getRestaurantName().isEmpty()) {
            tvRestaurantName.setText(order.getRestaurantName());
            tvRestaurantDesc.setText("");
            ivRestaurant.setImageResource(R.drawable.restaurant1);
        } else {
            tvRestaurantName.setText("未知餐馆");
            tvRestaurantDesc.setText("");
            ivRestaurant.setImageResource(R.drawable.restaurant1);
        }

        // 设置订单基本信息
        tvOrderId.setText(order.getOrderId());
        tvCreateTime.setText(order.getCreateTime());
        tvStatus.setText(order.getStatus());

        // 动态添加菜品列表
        llFoodList.removeAllViews();
        double foodTotal = 0;
        for (Food food : order.getFoodList()) {
            View foodView = LayoutInflater.from(context).inflate(R.layout.item_food_detail, llFoodList, false);

            ImageView ivFood = foodView.findViewById(R.id.iv_food);
            TextView tvFoodName = foodView.findViewById(R.id.tv_food_name);
            TextView tvFoodDesc = foodView.findViewById(R.id.tv_food_desc);
            TextView tvFoodPrice = foodView.findViewById(R.id.tv_food_price);
            TextView tvFoodCount = foodView.findViewById(R.id.tv_food_count);

            ivFood.setImageResource(food.getImageResId());
            tvFoodName.setText(food.getName());
            tvFoodDesc.setText(food.getDescription());
            tvFoodPrice.setText(String.format("¥%.2f", food.getPrice() * food.getCount()));
            tvFoodCount.setText("x" + food.getCount());

            llFoodList.addView(foodView);
            foodTotal += food.getPrice() * food.getCount();
        }

        // 设置费用明细
        tvFoodTotal.setText(String.format("¥%.2f", foodTotal));
        tvTotalPrice.setText(String.format("¥%.2f", order.getTotalPrice()));

        // 显示弹窗
        new AlertDialog.Builder(context)
                .setTitle("订单详情")
                .setView(dialogView)
                .setPositiveButton("关闭", (dialog, which) -> dialog.dismiss())
                .setCancelable(true)
                .show();
    }

    @Override
    public int getItemCount() {
        return orderList.size();
    }

    static class OrderViewHolder extends RecyclerView.ViewHolder {
        TextView tvOrderId, tvCreateTime, tvStatus, tvFoods, tvTotalPrice, tvRestaurantName;

        public OrderViewHolder(@NonNull View itemView) {
            super(itemView);
            tvOrderId = itemView.findViewById(R.id.tv_order_id);
            tvCreateTime = itemView.findViewById(R.id.tv_create_time);
            tvStatus = itemView.findViewById(R.id.tv_status);
            tvFoods = itemView.findViewById(R.id.tv_foods);
            tvTotalPrice = itemView.findViewById(R.id.tv_total_price);
            tvRestaurantName = itemView.findViewById(R.id.tv_restaurant_name);
        }
    }
}