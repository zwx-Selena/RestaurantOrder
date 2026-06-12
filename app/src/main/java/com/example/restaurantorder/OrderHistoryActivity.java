package com.example.restaurantorder;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.example.restaurantorder.adapter.OrderAdapter;
import com.example.restaurantorder.model.Order;

import java.util.List;

public class OrderHistoryActivity extends AppCompatActivity {

    private RecyclerView orderRecyclerView;
    private LinearLayout layoutEmptyOrder;
    private OrderAdapter adapter;
    private List<Order> orderList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_history);

        ImageView ivBack = findViewById(R.id.iv_back);
        ivBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        orderRecyclerView = findViewById(R.id.order_recycler_view);
        layoutEmptyOrder = findViewById(R.id.layout_empty_order);
        orderRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        orderList = DataManager.getInstance(this).getOrderList();
        if (orderList.isEmpty()) {
            layoutEmptyOrder.setVisibility(View.VISIBLE);
            orderRecyclerView.setVisibility(View.GONE);
        } else {
            layoutEmptyOrder.setVisibility(View.GONE);
            orderRecyclerView.setVisibility(View.VISIBLE);
            adapter = new OrderAdapter(this, orderList);
            orderRecyclerView.setAdapter(adapter);
        }
    }
}