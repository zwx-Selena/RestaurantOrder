package com.example.restaurantorder;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.Button;
import android.content.Intent;
import com.bumptech.glide.Glide;
import com.example.restaurantorder.adapter.FoodAdapter;
import com.example.restaurantorder.model.Food;
import com.example.restaurantorder.model.Restaurant;

public class RestaurantDetailActivity extends AppCompatActivity {

    private Button btnSettle;
    private ImageView ivBack;
    private ImageView ivRestaurant;
    private TextView tvName;
    private TextView tvRating;
    private TextView tvSales;
    private TextView tvDeliveryTime;
    private RecyclerView foodRecyclerView;
    private FoodAdapter adapter;

    private Restaurant restaurant;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_restaurant_detail);

        // 获取传递过来的餐馆ID
        int restaurantId = getIntent().getIntExtra("restaurant_id", -1);
        if (restaurantId == -1) {
            finish();
            return;
        }

        restaurant = DataManager.getInstance(this).getRestaurantById(restaurantId);
        if (restaurant == null) {
            finish();
            return;
        }

        initView();
        initData();
    }

    private void initView() {
        ivBack = findViewById(R.id.iv_back);
        ivRestaurant = findViewById(R.id.iv_restaurant);
        tvName = findViewById(R.id.tv_name);
        tvRating = findViewById(R.id.tv_rating);
        tvSales = findViewById(R.id.tv_sales);
        tvDeliveryTime = findViewById(R.id.tv_delivery_time);
        foodRecyclerView = findViewById(R.id.food_recycler_view);
        btnSettle = findViewById(R.id.btn_settle_detail);
        // 返回按钮点击事件
        ivBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void initData() {
        Glide.with(this)
                .load(restaurant.getImageResId())
                .placeholder(R.drawable.ic_launcher_background)
                .into(ivRestaurant);

        tvName.setText(restaurant.getName());
        tvRating.setText(String.valueOf(restaurant.getRating()));
        tvSales.setText("月售" + restaurant.getMonthlySales() + "单");
        tvDeliveryTime.setText(restaurant.getDeliveryTime());

        // 设置菜品列表
        foodRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new FoodAdapter(this, restaurant.getFoodList());
        foodRecyclerView.setAdapter(adapter);

        // 设置加入购物车点击事件
        adapter.setOnAddToCartListener(new FoodAdapter.OnAddToCartListener() {
            @Override
            public void onAddToCart(Food food) {
                // ✅ 新增：记录当前购物车所属的餐馆ID
                DataManager.getInstance(RestaurantDetailActivity.this).setCartRestaurantId(restaurant.getId());

                DataManager.getInstance(RestaurantDetailActivity.this).addToCart(food);
                Toast.makeText(RestaurantDetailActivity.this, "已加入购物车", Toast.LENGTH_SHORT).show();
            }
        });
        btnSettle.setOnClickListener(v -> {
            // 跳转到MainActivity并切换到购物车标签页
            Intent intent = new Intent(RestaurantDetailActivity.this, MainActivity.class);
            intent.putExtra("go_to_cart", true); // 告诉MainActivity要切换到购物车
            startActivity(intent);
            finish(); // 关闭当前详情页
        });
    }
}