package com.example.finalproject.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.example.finalproject.R;
import com.example.finalproject.models.Address;

import java.util.ArrayList;

public class AddressAdapter extends BaseAdapter {

    Context context;
    ArrayList<Address> addressArrayList = new ArrayList<>();
    LayoutInflater inflater;

    public AddressAdapter(Context context, ArrayList<Address> addressArrayList) {
        this.context = context;
        this.addressArrayList = addressArrayList;
        inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
    }

    @Override
    public int getCount() {
        return addressArrayList.size();
    }

    @Override
    public Object getItem(int position) {
        return addressArrayList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return addressArrayList.get(position).getId();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        View root = inflater.inflate(R.layout.address_design, parent, false);

        TextView tvLabel = root.findViewById(R.id.tvLabel);
        TextView tvDefaultBadge = root.findViewById(R.id.tvDefaultBadge);
        TextView tvFullName = root.findViewById(R.id.tvFullName);
        TextView tvFullAddress = root.findViewById(R.id.tvFullAddress);
        TextView tvPhoneNumber = root.findViewById(R.id.tvPhoneNumber);

        Address currentAddress = addressArrayList.get(position);

        tvLabel.setText(currentAddress.getLabel());
        tvFullName.setText(currentAddress.getFullName());
        tvFullAddress.setText(currentAddress.getStreetAddress() + ", " + currentAddress.getCity());
        tvPhoneNumber.setText(currentAddress.getPhoneNumber());

        // إظهار Badge "Default" فقط للعنوان الافتراضي
        if (currentAddress.isDefault()) {
            tvDefaultBadge.setVisibility(View.VISIBLE);
        } else {
            tvDefaultBadge.setVisibility(View.GONE);
        }

        return root;
    }
}
