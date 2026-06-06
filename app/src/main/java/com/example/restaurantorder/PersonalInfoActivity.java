package com.example.restaurantorder;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.restaurantorder.adapter.AvatarAdapter;

import de.hdodenhof.circleimageview.CircleImageView;

public class PersonalInfoActivity extends AppCompatActivity {

    private ImageView ivBack;
    private CircleImageView ivAvatar;
    private TextView tvUsername, tvPhone, tvAddress;
    private LinearLayout llUsername, llAvatar, llPhone, llAddress, llOrderHistory;

    // 头像资源（和MineFragment一致）
    private final int[] AVATAR_RES_IDS = {
            R.drawable.avatar, R.drawable.avatar1, R.drawable.avatar2, R.drawable.avatar3,
            R.drawable.avatar4, R.drawable.avatar5, R.drawable.avatar6, R.drawable.avatar7
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_personal_info);

        initView();
        initData();
        initClick();
    }

    private void initView() {
        ivBack = findViewById(R.id.iv_back);
        ivAvatar = findViewById(R.id.iv_avatar);
        tvUsername = findViewById(R.id.tv_username);
        tvPhone = findViewById(R.id.tv_phone);
        tvAddress = findViewById(R.id.tv_address);
        llUsername = findViewById(R.id.ll_username);
        llAvatar = findViewById(R.id.ll_avatar);
        llPhone = findViewById(R.id.ll_phone);
        llAddress = findViewById(R.id.ll_address);
        llOrderHistory = findViewById(R.id.ll_order_history);
    }

    // 加载用户数据
    private void initData() {
        DataManager dm = DataManager.getInstance(this);
        tvUsername.setText(dm.getUsername());
        tvPhone.setText(dm.getPhone());
        tvAddress.setText(dm.getAddress());
        ivAvatar.setImageResource(dm.getAvatarResId());
    }

    // 所有点击事件
    private void initClick() {
        // 返回
        ivBack.setOnClickListener(v -> finish());

        // 修改用户名
        llUsername.setOnClickListener(v -> showEditDialog("修改用户名", tvUsername.getText().toString(), value -> {
            DataManager.getInstance(this).setUsername(value);
            tvUsername.setText(value);
            Toast.makeText(this, "修改成功", Toast.LENGTH_SHORT).show();
        }));

        // 更换头像
        llAvatar.setOnClickListener(v -> showAvatarDialog());

        // 修改手机号
        llPhone.setOnClickListener(v -> showEditDialog("修改手机号", tvPhone.getText().toString(), value -> {
            DataManager.getInstance(this).setPhone(value);
            tvPhone.setText(value);
            Toast.makeText(this, "修改成功", Toast.LENGTH_SHORT).show();
        }));

        // 修改地址
        llAddress.setOnClickListener(v -> showEditDialog("修改收货地址", tvAddress.getText().toString(), value -> {
            DataManager.getInstance(this).setAddress(value);
            tvAddress.setText(value);
            Toast.makeText(this, "修改成功", Toast.LENGTH_SHORT).show();
        }));

        // 订单历史
        llOrderHistory.setOnClickListener(v -> {
            startActivity(new Intent(this, OrderHistoryActivity.class));
        });
    }

    // 通用输入弹窗
    private void showEditDialog(String title, String defaultText, OnConfirm callback) {
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_input, null);
        EditText et = view.findViewById(R.id.et_input);
        et.setText(defaultText);
        et.setSelection(defaultText.length());

        new AlertDialog.Builder(this)
                .setTitle(title)
                .setView(view)
                .setPositiveButton("确定", (d, w) -> {
                    String text = et.getText().toString().trim();
                    if (!text.isEmpty()) callback.onResult(text);
                    else Toast.makeText(this, "不能为空", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("取消", null)
                .show();
    }

    // 头像选择弹窗
    private void showAvatarDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_avatar_select, null);
        builder.setView(dialogView);
        AlertDialog dialog = builder.create();

        GridView gridView = dialogView.findViewById(R.id.grid_view_avatars);
        gridView.setAdapter(new AvatarAdapter(this, AVATAR_RES_IDS));

        gridView.setOnItemClickListener((parent, view, position, id) -> {
            int avatar = AVATAR_RES_IDS[position];
            DataManager.getInstance(this).setAvatarResId(avatar);
            ivAvatar.setImageResource(avatar);
            dialog.dismiss();
        });
        dialog.show();
    }

    // 回调接口
    private interface OnConfirm {
        void onResult(String value);
    }

    @Override
    protected void onResume() {
        super.onResume();
        initData();
    }
}