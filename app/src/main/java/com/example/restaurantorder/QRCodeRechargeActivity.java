package com.example.restaurantorder;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class QRCodeRechargeActivity extends AppCompatActivity {

    private static final double MAX_BALANCE = 1000000.0; // 充值上限100万
    private static final double RECHARGE_AMOUNT = 10000.0; // 每次充值10000元

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_qrcode_recharge);

        // 返回按钮
        findViewById(R.id.iv_back).setOnClickListener(v -> finish());

        // 一键充值按钮
        Button btnRecharge = findViewById(R.id.btn_recharge_10000);
        btnRecharge.setOnClickListener(v -> {
            DataManager dataManager = DataManager.getInstance(this);
            double currentBalance = dataManager.getBalance();
            double newBalance = currentBalance + RECHARGE_AMOUNT;

            // 检查是否超过充值上限
            if (newBalance > MAX_BALANCE) {
                Toast.makeText(this, "充值失败！账户余额上限为100万元", Toast.LENGTH_SHORT).show();
                return;
            }

            // 更新余额
            dataManager.setBalance(newBalance);
            Toast.makeText(this, String.format("充值成功！余额：¥%.2f", newBalance), Toast.LENGTH_SHORT).show();
        });
    }
}