package com.example.finalproject.utils;

import android.content.Context;
import android.widget.Toast;

import com.example.finalproject.R;
import com.example.finalproject.models.MyOrder;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class OrderManager {

    private Context context;

    // تُستدعى بعد وصول الطلبات من Firebase
    public interface OrdersCallback {
        void onOrdersLoaded(ArrayList<MyOrder> orders);
    }

    public OrderManager(Context context) {
        this.context = context.getApplicationContext();
    }

    // المسار: users / uid / orders
    private CollectionReference ordersRef() {
        String uid = FirebaseAuth.getInstance().getCurrentUser().getUid();
        return FirebaseFirestore.getInstance()
                .collection("users").document(uid).collection("orders");
    }

    public void addOrder(MyOrder order) {
        Map<String, Object> data = new HashMap<>();
        data.put("id", order.getId());
        data.put("orderId", order.getOrderId());
        data.put("date", order.getOrderDate());
        data.put("productName", order.getProductName());
        data.put("productVariant", order.getProductVariant());
        data.put("price", order.getPrice());
        data.put("totalPrice", order.getTotalPrice());
        data.put("itemCount", order.getItemCount());
        data.put("status", order.getStatus());
        data.put("createdAt", System.currentTimeMillis());

        ordersRef().add(data).addOnCompleteListener(new OnCompleteListener<DocumentReference>() {
            @Override
            public void onComplete(Task<DocumentReference> task) {
                if (!task.isSuccessful()) {
                    Toast.makeText(context, task.getException().getMessage(), Toast.LENGTH_LONG).show();
                }
            }
        });
    }

    // الأحدث أولاً
    public void getAllOrders(final OrdersCallback callback) {
        ordersRef().orderBy("createdAt", Query.Direction.DESCENDING).get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(Task<QuerySnapshot> task) {
                        if (!task.isSuccessful()) {
                            Toast.makeText(context, task.getException().getMessage(), Toast.LENGTH_LONG).show();
                            return;
                        }
                        ArrayList<MyOrder> orders = new ArrayList<>();
                        for (DocumentSnapshot doc : task.getResult().getDocuments()) {
                            orders.add(new MyOrder(
                                    doc.getLong("id").intValue(),
                                    doc.getString("orderId"),
                                    doc.getString("date"),
                                    doc.getString("productName"),
                                    doc.getString("productVariant"),
                                    doc.getDouble("price"),
                                    doc.getDouble("totalPrice"),
                                    doc.getLong("itemCount").intValue(),
                                    doc.getString("status"),
                                    R.drawable.ic_orders));
                        }
                        callback.onOrdersLoaded(orders);
                    }
                });
    }
}