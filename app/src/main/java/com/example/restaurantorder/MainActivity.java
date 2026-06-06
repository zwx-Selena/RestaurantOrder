package com.example.restaurantorder;
import android.content.Intent;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import android.os.Bundle;
import android.view.MenuItem;

import com.example.restaurantorder.fragment.CartFragment;
import com.example.restaurantorder.fragment.HomeFragment;
import com.example.restaurantorder.fragment.MineFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import android.content.Intent;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private BottomNavigationView bottomNavigationView;
    private HomeFragment homeFragment;
    private CartFragment cartFragment;
    private MineFragment mineFragment;
    private Fragment[] fragments;
    private int lastFragmentIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initView();
        initFragment();

        // 处理从餐馆详情页跳转过来切换到购物车标签
        Intent intent = getIntent();
        if (intent.getBooleanExtra("go_to_cart", false)) {
            // 切换到购物车标签（R.id.nav_cart是你底部导航购物车的id）
            bottomNavigationView.setSelectedItemId(R.id.nav_cart);
        }
    }

    private void initView() {
        bottomNavigationView = findViewById(R.id.bottom_navigation);
        bottomNavigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int itemId = item.getItemId();
                if (itemId == R.id.nav_home) {
                    switchFragment(0);
                    return true;
                } else if (itemId == R.id.nav_cart) {
                    switchFragment(1);
                    return true;
                } else if (itemId == R.id.nav_mine) {
                    switchFragment(2);
                    return true;
                }
                return false;
            }
        });
    }

    private void initFragment() {
        homeFragment = new HomeFragment();
        cartFragment = new CartFragment();
        mineFragment = new MineFragment();
        fragments = new Fragment[]{homeFragment, cartFragment, mineFragment};

        // 显示第一个Fragment
        getSupportFragmentManager().beginTransaction()
                .add(R.id.fragment_container, homeFragment)
                .show(homeFragment)
                .commit();
    }

    private void switchFragment(int index) {
        if (lastFragmentIndex == index) return;

        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.hide(fragments[lastFragmentIndex]);

        if (!fragments[index].isAdded()) {
            transaction.add(R.id.fragment_container, fragments[index]);
        }

        transaction.show(fragments[index]).commitAllowingStateLoss();
        lastFragmentIndex = index;
    }
}