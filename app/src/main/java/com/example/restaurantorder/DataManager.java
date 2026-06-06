package com.example.restaurantorder;

import android.content.Context;
import android.widget.Toast;

import com.example.restaurantorder.model.Food;
import com.example.restaurantorder.model.Order;
import com.example.restaurantorder.model.Restaurant;

import java.util.ArrayList;
import java.util.List;

public class DataManager {

    private static DataManager instance;
    private Context context;
    private List<Restaurant> restaurantList;
    private List<Food> cartList;
    private List<Order> orderList;
    private double balance;

    // 购物车所属餐馆ID
    private int cartRestaurantId = -1;

    // ==================== 新增：用户信息字段 ====================
    private String username = "用户";       // 默认用户名
    private String phone = "未绑定";        // 默认手机号
    private String address = "未设置";      // 默认收货地址

    // 头像资源ID
    private int avatarResId = R.drawable.avatar;

    private DataManager(Context context) {
        this.context = context.getApplicationContext();
        restaurantList = new ArrayList<>();
        cartList = new ArrayList<>();
        orderList = new ArrayList<>();
        balance = 0.00;
        initData();
    }

    public static DataManager getInstance(Context context) {
        if (instance == null) {
            synchronized (DataManager.class) {
                if (instance == null) {
                    instance = new DataManager(context);
                }
            }
        }
        return instance;
    }

    // ==================== 新增：用户信息 Get/Set 方法 ====================
    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public String getPhone() {
        return phone;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }

    // 初始化数据
    private void initData() {
        // 肯德基
        List<Food> kfcFoods = new ArrayList<>();
        kfcFoods.add(new Food(1, "双层牛肉堡", "双层牛肉饼+芝士+生菜", 22.0, R.drawable.food1, 1));
        kfcFoods.add(new Food(2, "薯条(大)", "金黄酥脆，现炸现卖", 12.0, R.drawable.food2, 1));
        kfcFoods.add(new Food(3, "百事可乐(中)", "冰爽解渴", 8.0, R.drawable.food3, 1));
        kfcFoods.add(new Food(4, "奥尔良烤翅", "蜜汁腌制，外焦里嫩", 15.0, R.drawable.food4, 1));
        Restaurant kfc = new Restaurant(1,"肯德基(宜宾店)","全球连锁快餐品牌",4.8f,5689,"30-40分钟",R.drawable.restaurant1,kfcFoods);
        restaurantList.add(kfc);

        // 麦当劳
        List<Food> mcdFoods = new ArrayList<>();
        mcdFoods.add(new Food(5, "麦辣鸡腿堡", "香辣酥脆，经典口味", 19.0, R.drawable.food5, 2));
        mcdFoods.add(new Food(6, "麦旋风(奥利奥)", "奥利奥碎+香草冰淇淋", 14.0, R.drawable.food6, 2));
        mcdFoods.add(new Food(7, "薯条(中)", "金黄酥脆，咸香可口", 11.0, R.drawable.food7, 2));
        Restaurant mcd = new Restaurant(2,"麦当劳(莱茵店)","麦当劳，我就喜欢",4.7f,4231,"25-35分钟",R.drawable.restaurant2,mcdFoods);
        restaurantList.add(mcd);

        // 川味轩
        List<Food> chuanFoods = new ArrayList<>();
        chuanFoods.add(new Food(8, "回锅肉盖饭", "五花肉+青椒+蒜苗", 22.0, R.drawable.food8, 3));
        chuanFoods.add(new Food(9, "麻婆豆腐盖饭", "麻辣鲜香，下饭神器", 18.0, R.drawable.food9, 3));
        chuanFoods.add(new Food(10, "鱼香肉丝盖饭", "酸甜可口，肉丝滑嫩", 20.0, R.drawable.food10, 3));
        Restaurant chuan = new Restaurant(3,"川味轩","正宗四川川菜",4.6f,3125,"40-50分钟",R.drawable.restaurant3,chuanFoods);
        restaurantList.add(chuan);
    }

    // 添加到购物车（餐馆隔离）
    public void addToCart(Food food) {
        if (!cartList.isEmpty() && cartList.get(0).getRestaurantId() != food.getRestaurantId()) {
            clearCart();
            Toast.makeText(context, "已清空其他餐馆的购物车", Toast.LENGTH_SHORT).show();
        }
        for (Food cartFood : cartList) {
            if (cartFood.getId() == food.getId()) {
                cartFood.setCount(cartFood.getCount() + 1);
                return;
            }
        }
        food.setCount(1);
        cartList.add(food);
        cartRestaurantId = food.getRestaurantId();
    }

    // 基础方法
    public List<Restaurant> getRestaurantList() { return restaurantList; }
    public Restaurant getRestaurantById(int id) {
        for (Restaurant r : restaurantList) if (r.getId() == id) return r; return null;
    }
    public List<Food> getCartList() { return cartList; }
    public void clearCart() { cartList.clear(); cartRestaurantId = -1; }
    public double getCartTotal() { double t=0; for(Food f:cartList)t+=f.getPrice()*f.getCount(); return t; }
    public void addOrder(Order o) { orderList.add(0,o); }
    public List<Order> getOrderList() { return orderList; }
    public double getBalance() { return balance; }
    public void setBalance(double b) { this.balance = b; }
    public int getAvatarResId() { return avatarResId; }
    public void setAvatarResId(int a) { this.avatarResId = a; }
    public void addRestaurantSales(int id,int c) {
        Restaurant r=getRestaurantById(id); if(r!=null) r.addMonthlySales(c);
    }
    public int getCartRestaurantId() { return cartRestaurantId; }
    public void setCartRestaurantId(int c) { cartRestaurantId = c; }
}