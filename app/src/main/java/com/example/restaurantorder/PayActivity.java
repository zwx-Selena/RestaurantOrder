package com.example.restaurantorder;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.restaurantorder.model.Food;
import com.example.restaurantorder.model.Order;
import com.example.restaurantorder.model.Restaurant;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;

public class PayActivity extends AppCompatActivity {

    private TextView tvTotalPrice;
    private Button btnPay;
    private double totalPrice;
    private int restaurantId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pay);

        totalPrice = getIntent().getDoubleExtra("total_price", 0);
        restaurantId = getIntent().getIntExtra("restaurant_id", 1);

        initView();
        initData();
    }

    private void initView() {
        tvTotalPrice = findViewById(R.id.tv_total_price);
        btnPay = findViewById(R.id.btn_pay);
        findViewById(R.id.iv_back).setOnClickListener(v -> finish());
    }

    private void initData() {
        tvTotalPrice.setText(String.format("¥%.2f", totalPrice));

        btnPay.setOnClickListener(v -> {
            DataManager dataManager = DataManager.getInstance(PayActivity.this);
            double balance = dataManager.getBalance();

            // ==================== 新增：第一步 校验手机号和收货地址 ====================
            String phone = dataManager.getPhone();
            String address = dataManager.getAddress();
            // 判断是否为默认未填写状态
            if (phone.equals("未绑定") || address.equals("未设置")) {
                showInfoDialog(); // 弹出填写信息弹窗
                return;
            }

            // ==================== 第二步 校验余额（弹窗替换Toast） ====================
            if (balance < totalPrice) {
                showRechargeDialog(); // 弹出充值弹窗
                return;
            }

            // ==================== 原有支付逻辑（不变） ====================
            dataManager.setBalance(balance - totalPrice);

            String orderId = UUID.randomUUID().toString().substring(0, 8);
            String createTime = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(new Date());

            // 获取餐馆信息
            Restaurant restaurant = dataManager.getRestaurantById(restaurantId);
            String restaurantName = restaurant != null ? restaurant.getName() : "未知餐馆";

            // 创建订单，包含餐馆信息
            // 复制购物车列表，避免清空购物车时影响订单数据
            List<Food> orderFoodList = new ArrayList<>(dataManager.getCartList());
            Order order = new Order(orderId, orderFoodList, totalPrice, createTime, "已完成", restaurantId, restaurantName);
            dataManager.addOrder(order);

            int totalCount = 0;
            for (Food food : dataManager.getCartList()) {
                totalCount += food.getCount();
            }
            dataManager.addRestaurantSales(restaurantId, totalCount);
            dataManager.clearCart();

            Toast.makeText(PayActivity.this, "支付成功！", Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(PayActivity.this, MainActivity.class);
            intent.putExtra("go_to_mine", true);
            startActivity(intent);
            finish();
        });
    }

    // ==================== 新增：信息未完善弹窗 ====================
    private void showInfoDialog() {
        new AlertDialog.Builder(this)
                .setTitle("提示")
                .setMessage("您还未填写手机号或收货地址，请先完善信息")
                .setPositiveButton("去填写", (dialog, which) -> {
                    // 跳转到个人信息页面填写
                    Intent intent = new Intent(this, PersonalInfoActivity.class);
                    startActivity(intent);
                })
                .setNegativeButton("取消", null)
                .show();
    }

    // ==================== 新增：余额不足弹窗 ====================
    private void showRechargeDialog() {
        new AlertDialog.Builder(this)
                .setTitle("提示")
                .setMessage("余额不足，请先充值")
                .setPositiveButton("去充值", (dialog, which) -> {
                    // 跳转到充值页面
                    Intent intent = new Intent(this, QRCodeRechargeActivity.class);
                    startActivity(intent);
                })
                .setNegativeButton("取消", null)
                .show();
    }
}