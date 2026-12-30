package com.example.finalproject.activities;

import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.finalproject.R;
import com.example.finalproject.adapters.MyOrderAdapter;
import com.example.finalproject.models.MyOrder;
import com.example.finalproject.utils.OrderManager;

import java.util.ArrayList;

public class MyOrdersActivity extends AppCompatActivity {

    private ListView listViewOrders;
    private ArrayList<MyOrder> allOrders = new ArrayList<>();
    private MyOrderAdapter adapter;
    private OrderManager orderManager;
    private TextView[] tabs;
    private String[] statuses = {"All", "Processing", "Shipped", "Delivered", "Cancelled"};
    private int selectedTab = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_order);

        orderManager = new OrderManager(this);

        ImageView btnBack = findViewById(R.id.btnBack);
        listViewOrders = findViewById(R.id.listViewOrders);
        tabs = new TextView[]{
                findViewById(R.id.tabAll),
                findViewById(R.id.tabProcessing),
                findViewById(R.id.tabShipped),
                findViewById(R.id.tabDelivered),
                findViewById(R.id.tabCancelled)
        };

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        for (int i = 0; i < tabs.length; i++) {
            final int index = i;
            tabs[i].setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    selectedTab = index;
                    showOrders();
                }
            });
        }
    }

    private void loadOrders() {
        orderManager.getAllOrders(new OrderManager.OrdersCallback() {
            @Override
            public void onOrdersLoaded(ArrayList<MyOrder> orders) {
                allOrders = orders;
                showOrders();
            }
        });
    }

    // عرض طلبات التبويب المختار وتلوينه
    private void showOrders() {
        for (int i = 0; i < tabs.length; i++) {
            boolean selected = i == selectedTab;
            tabs[i].setTextColor(getColor(selected ? R.color.purple_primary : R.color.gray_text));
            tabs[i].setTypeface(null, selected ? Typeface.BOLD : Typeface.NORMAL);
        }

        ArrayList<MyOrder> filtered = new ArrayList<>();
        for (MyOrder order : allOrders) {
            if (selectedTab == 0 || statuses[selectedTab].equals(order.getStatus())) {
                filtered.add(order);
            }
        }

        adapter = new MyOrderAdapter(this, filtered);
        listViewOrders.setAdapter(adapter);

        if (filtered.isEmpty()) {
            Toast.makeText(this, R.string.msg_no_orders, Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadOrders();
    }
}