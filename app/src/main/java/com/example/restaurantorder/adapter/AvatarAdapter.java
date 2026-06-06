package com.example.restaurantorder.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;

public class AvatarAdapter extends BaseAdapter {

    private Context context;
    private int[] avatarResIds;

    public AvatarAdapter(Context context, int[] avatarResIds) {
        this.context = context;
        this.avatarResIds = avatarResIds;
    }

    @Override
    public int getCount() {
        return avatarResIds.length;
    }

    @Override
    public Object getItem(int position) {
        return avatarResIds[position];
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ImageView imageView;
        if (convertView == null) {
            imageView = new ImageView(context);
            imageView.setLayoutParams(new ViewGroup.LayoutParams(120, 120));
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            imageView.setPadding(8, 8, 8, 8);
        } else {
            imageView = (ImageView) convertView;
        }

        imageView.setImageResource(avatarResIds[position]);
        return imageView;
    }
}