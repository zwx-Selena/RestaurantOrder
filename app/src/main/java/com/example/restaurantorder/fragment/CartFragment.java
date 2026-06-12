package com.example.restaurantorder.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.restaurantorder.DataManager;
import com.example.restaurantorder.PayActivity;
import com.example.restaurantorder.R;
import com.example.restaurantorder.adapter.CartAdapter;
import com.example.restaurantorder.model.Food;

import java.util.List;

public class CartFragment extends Fragment {

    private RecyclerView cartRecyclerView;
    private CartAdapter cartAdapter;
    private TextView tvTotalPrice;
    private Button btnSettle;
    private LinearLayout layoutEmpty;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_cart, container, false);
        cartRecyclerView = view.findViewById(R.id.cart_recycler_view);
        tvTotalPrice = view.findViewById(R.id.tv_total_price);
        btnSettle = view.findViewById(R.id.btn_settle);
        layoutEmpty = view.findViewById(R.id.layout_empty);
        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        cartRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        cartAdapter = new CartAdapter(getContext());
        cartAdapter.setOnTotalPriceChangedListener(totalPrice -> {
            updateCartData();
        });
        cartRecyclerView.setAdapter(cartAdapter);

        // 结算按钮点击事件
        btnSettle.setOnClickListener(v -> {
            List<Food> cartList = DataManager.getInstance(getContext()).getCartList();
            if (cartList.isEmpty()) {
                Toast.makeText(getContext(), "购物车是空的", Toast.LENGTH_SHORT).show();
                return;
            }

            double total = DataManager.getInstance(getContext()).getCartTotal();
            // ✅ 新增：获取购物车所属的餐馆ID并传递给PayActivity
            int restaurantId = DataManager.getInstance(getContext()).getCartRestaurantId();

            Intent intent = new Intent(getActivity(), PayActivity.class);
            intent.putExtra("total_price", total);
            intent.putExtra("restaurant_id", restaurantId);
            startActivity(intent);
        });
    }

    // 每次页面显示时自动刷新购物车数据和总计
    @Override
    public void onResume() {
        super.onResume();
        updateCartData();
    }

    private void updateCartData() {
        List<Food> cartList = DataManager.getInstance(getContext()).getCartList();
        cartAdapter.setData(cartList);

        if (cartList.isEmpty()) {
            layoutEmpty.setVisibility(View.VISIBLE);
            cartRecyclerView.setVisibility(View.GONE);
            tvTotalPrice.setText("¥0.00");
        } else {
            layoutEmpty.setVisibility(View.GONE);
            cartRecyclerView.setVisibility(View.VISIBLE);
            double total = DataManager.getInstance(getContext()).getCartTotal();
            tvTotalPrice.setText(String.format("¥%.2f", total));
        }
    }
}