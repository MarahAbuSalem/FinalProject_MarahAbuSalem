package com.example.finalproject.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.finalproject.R;
import com.example.finalproject.adapters.MyOrderAdapter;
import com.example.finalproject.models.MyOrder;
import com.example.finalproject.utils.OrderManager;

import java.util.ArrayList;

public class MyOrdersActivity extends AppCompatActivity {

    private ListView listViewOrders;
    private ArrayList<MyOrder> orderList;
    private MyOrderAdapter adapter;
    private OrderManager orderManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_order);

        orderManager = new OrderManager(this);

        ImageView btnBack = findViewById(R.id.btnBack);
        listViewOrders = findViewById(R.id.listViewOrders);

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    // جلب الطلبات الحقيقية المخزنة فعلياً وعرضها بالقائمة
    private void loadOrders() {
        orderManager.getAllOrders(new OrderManager.OrdersCallback() {
            @Override
            public void onOrdersLoaded(ArrayList<MyOrder> orders) {
                orderList = orders;
                if (orderList.isEmpty()) {
                    Toast.makeText(MyOrdersActivity.this, "No orders yet. Start shopping!", Toast.LENGTH_SHORT).show();
                }
                adapter = new MyOrderAdapter(MyOrdersActivity.this, orderList);
                listViewOrders.setAdapter(adapter);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        // إعادة تحميل الطلبات في كل مرة نرجع فيها لهذه الصفحة
        // (مهم جداً لو المستخدم عمل طلب جديد من Checkout ورجع هون)
        loadOrders();
    }
}