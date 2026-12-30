package com.example.finalproject.adapters;

import java.util.Locale;
import androidx.appcompat.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.finalproject.R;
import com.example.finalproject.models.MyOrder;

import java.util.ArrayList;

public class MyOrderAdapter extends BaseAdapter {

    Context context;
    ArrayList<MyOrder> orderArrayList = new ArrayList<>();
    LayoutInflater inflater;

    public MyOrderAdapter(Context context, ArrayList<MyOrder> orderArrayList) {
        this.context = context;
        this.orderArrayList = orderArrayList;
        inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
    }

    @Override
    public int getCount() {
        return orderArrayList.size();
    }

    @Override
    public Object getItem(int position) {
        return orderArrayList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return orderArrayList.get(position).getId();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        View root = inflater.inflate(R.layout.my_order_design, parent, false);

        TextView tvOrderId = root.findViewById(R.id.tvOrderId);
        TextView tvOrderDate = root.findViewById(R.id.tvOrderDate);
        ImageView imgProduct = root.findViewById(R.id.imgProduct);
        TextView tvProductName = root.findViewById(R.id.tvProductName);
        TextView tvProductVariant = root.findViewById(R.id.tvProductVariant);
        TextView tvPrice = root.findViewById(R.id.tvPrice);
        TextView tvStatus = root.findViewById(R.id.tvStatus);
        TextView tvTotal = root.findViewById(R.id.tvTotal);

        TextView tvViewDetails = root.findViewById(R.id.tvViewDetails);

        // ربط العناصر بالبيانات
        final MyOrder order = orderArrayList.get(position);
        final Context context = parent.getContext();

        tvOrderId.setText(context.getString(R.string.order_number, order.getOrderId()));
        tvOrderDate.setText(order.getOrderDate());
        imgProduct.setImageResource(order.getImageResId());
        tvProductName.setText(order.getProductName());
        tvProductVariant.setText(order.getProductVariant());
        tvPrice.setText(money(order.getPrice()));
        tvStatus.setText(statusText(context, order.getStatus()));
        tvTotal.setText(context.getString(R.string.order_total,
                money(order.getTotalPrice()), order.getItemCount()));

        tvViewDetails.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDetails(context, order);
            }
        });

        return root;
    }

    private void showDetails(Context context, MyOrder order) {
        String details = context.getString(R.string.details_date) + ": " + order.getOrderDate()
                + "\n" + context.getString(R.string.details_status) + ": " + statusText(context, order.getStatus())
                + "\n" + context.getString(R.string.details_payment) + ": " + order.getProductVariant()
                + "\n\n" + context.getString(R.string.details_products) + ":\n" + order.getProductName()
                + "\n\n" + context.getString(R.string.sub_total) + ": " + money(order.getPrice())
                + "\n" + context.getString(R.string.total) + ": " + money(order.getTotalPrice());

        new AlertDialog.Builder(context)
                .setTitle(context.getString(R.string.order_number, order.getOrderId()))
                .setMessage(details)
                .setPositiveButton(R.string.ok_btn, null)
                .show();
    }

    private String money(double value) {
        return String.format(Locale.US, "$%.2f", value);
    }

    // الحالة محفوظة بالإنجليزية، ونترجمها عند العرض فقط
    private String statusText(Context context, String status) {
        if ("Processing".equals(status)) return context.getString(R.string.processing_tab);
        if ("Shipped".equals(status)) return context.getString(R.string.shipped_tab);
        if ("Delivered".equals(status)) return context.getString(R.string.delivered_tab);
        if ("Cancelled".equals(status)) return context.getString(R.string.cancelled_tab);
        return status;
    }
}