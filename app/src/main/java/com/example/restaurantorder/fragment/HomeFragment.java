package com.example.restaurantorder.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.restaurantorder.DataManager;
import com.example.restaurantorder.R;
import com.example.restaurantorder.RestaurantDetailActivity;
import com.example.restaurantorder.adapter.RestaurantAdapter;
import com.example.restaurantorder.model.Restaurant;

public class HomeFragment extends Fragment {

    private RecyclerView restaurantRecyclerView;
    private RestaurantAdapter restaurantAdapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);
        restaurantRecyclerView = view.findViewById(R.id.restaurant_recycler_view);
        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // 初始化餐馆列表
        restaurantRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        restaurantAdapter = new RestaurantAdapter(getContext(), DataManager.getInstance(getContext()).getRestaurantList());
        restaurantRecyclerView.setAdapter(restaurantAdapter);

        // 餐馆列表点击事件（跳转详情页）
        restaurantAdapter.setOnItemClickListener(new RestaurantAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(Restaurant restaurant) {
                Intent intent = new Intent(getActivity(), RestaurantDetailActivity.class);
                intent.putExtra("restaurant_id", restaurant.getId());
                startActivity(intent);
            }
        });
    }
}