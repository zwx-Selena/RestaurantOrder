package com.example.restaurantorder.fragment;

import com.example.restaurantorder.PersonalInfoActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.restaurantorder.DataManager;
import com.example.restaurantorder.OrderHistoryActivity;
import com.example.restaurantorder.QRCodeRechargeActivity;
import com.example.restaurantorder.R;

public class MineFragment extends Fragment {

    private ImageView ivAvatar;
    // 新增：用户名控件
    private TextView tvMineName;
    private TextView tvBalance;
    private Button btnRecharge;
    private LinearLayout btnOrderHistory;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_mine, container, false);
        ivAvatar = view.findViewById(R.id.iv_avatar);
        // 新增：绑定用户名控件
        tvMineName = view.findViewById(R.id.tv_mine_name);
        tvBalance = view.findViewById(R.id.tv_balance);
        btnRecharge = view.findViewById(R.id.btn_recharge);
        btnOrderHistory = view.findViewById(R.id.btn_order_history);
        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        DataManager dataManager = DataManager.getInstance(getContext());
        // 刷新头像
        ivAvatar.setImageResource(dataManager.getAvatarResId());
        // 新增：同步刷新用户名（核心修复）
        tvMineName.setText(dataManager.getUsername());
        // 刷新余额
        double balance = dataManager.getBalance();
        tvBalance.setText(String.format("¥%.2f", balance));
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // 右上角设置图标
        ImageView ivSettings = view.findViewById(R.id.iv_settings);
        ivSettings.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), PersonalInfoActivity.class);
            startActivity(intent);
        });

        // 充值按钮
        btnRecharge.setOnClickListener(v -> {
            v.animate().scaleX(0.9f).scaleY(0.9f).setDuration(100).withEndAction(() -> {
                v.animate().scaleX(1f).scaleY(1f).setDuration(100).start();
                Intent intent = new Intent(getActivity(), QRCodeRechargeActivity.class);
                startActivity(intent);
            }).start();
        });

        // 订单历史
        btnOrderHistory.setOnClickListener(v -> {
            v.animate().scaleX(0.9f).scaleY(0.9f).setDuration(100).withEndAction(() -> {
                v.animate().scaleX(1f).scaleY(1f).setDuration(100).start();
                Intent intent = new Intent(getActivity(), OrderHistoryActivity.class);
                startActivity(intent);
            }).start();
        });
    }
}