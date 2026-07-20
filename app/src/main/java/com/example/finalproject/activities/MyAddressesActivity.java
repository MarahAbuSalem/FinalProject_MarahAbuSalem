package com.example.finalproject.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.finalproject.R;
import com.example.finalproject.adapters.AddressAdapter;
import com.example.finalproject.models.Address;

import java.util.ArrayList;

public class MyAddressesActivity extends AppCompatActivity {

    private ListView listViewAddresses;
    private ArrayList<Address> addressList;
    private AddressAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_addresses);

        ImageView btnBack = findViewById(R.id.btnBack);
        TextView btnAddNew = findViewById(R.id.btnAddNew);
        listViewAddresses = findViewById(R.id.listViewAddresses);

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        btnAddNew.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MyAddressesActivity.this, com.example.finalproject.AddAddressActivity.class);
                startActivity(intent);
            }
        });

        setupAddressData();

        adapter = new AddressAdapter(this, addressList);
        listViewAddresses.setAdapter(adapter);
    }

    private void setupAddressData() {
        addressList = new ArrayList<>();

        addressList.add(new Address(
                1,
                "Home",
                "John Doe",
                "123 Main Street, Gaza City",
                "Palestine",
                "+970 59 123 4567",
                true
        ));

        addressList.add(new Address(
                2,
                "Work",
                "John Doe",
                "Al-Wehda Street, Near Al-Shifa Hospital",
                "Gaza City, Palestine",
                "+970 59 765 4321",
                false
        ));

        addressList.add(new Address(
                3,
                "Parents Home",
                "John Doe",
                "Al-Nuseirat Camp, Al-Bahr Street",
                "Gaza, Palestine",
                "+970 59 987 6543",
                false
        ));
    }

    @Override
    protected void onResume() {
        super.onResume();
        // تحديث القائمة تلقائياً عند الرجوع من صفحة Add Address
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }
}
