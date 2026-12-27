package com.example.finalproject.utils;

import android.content.Context;
import android.widget.Toast;

import com.example.finalproject.models.Address;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FieldValue;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QuerySnapshot;
import com.google.firebase.firestore.SetOptions;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class AddressManager {

    private Context context;

    public interface AddressesCallback {
        void onAddressesLoaded(ArrayList<Address> addresses);
    }

    public interface DefaultAddressCallback {
        void onAddressLoaded(Address address); // null إذا لا يوجد عنوان
    }

    public AddressManager(Context context) {
        this.context = context.getApplicationContext();
    }

    // المسار: users / uid
    private DocumentReference userRef() {
        String uid = FirebaseAuth.getInstance().getCurrentUser().getUid();
        return FirebaseFirestore.getInstance().collection("users").document(uid);
    }

    private Map<String, Object> toMap(Address address) {
        Map<String, Object> data = new HashMap<>();
        data.put("id", address.getId());
        data.put("label", address.getLabel());
        data.put("fullName", address.getFullName());
        data.put("street", address.getStreetAddress());
        data.put("city", address.getCity());
        data.put("phone", address.getPhoneNumber());
        return data;
    }

    // رقم العنوان الافتراضي يُحفظ في مستند المستخدم، فيكون واحداً دائماً
    private void setDefaultId(int id) {
        Map<String, Object> data = new HashMap<>();
        data.put("defaultAddressId", id);
        userRef().set(data, SetOptions.merge());
    }

    public void addAddress(Address address) {
        Map<String, Object> data = toMap(address);
        data.put("createdAt", System.currentTimeMillis());
        userRef().collection("addresses").document(String.valueOf(address.getId())).set(data);
        if (address.isDefault()) {
            setDefaultId(address.getId());
        }
    }

    public void updateAddress(final Address address) {
        userRef().collection("addresses").document(String.valueOf(address.getId()))
                .set(toMap(address), SetOptions.merge());
        if (address.isDefault()) {
            setDefaultId(address.getId());
            return;
        }
        // إذا أُلغيت العلامة عن العنوان الافتراضي
        userRef().get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(Task<DocumentSnapshot> task) {
                if (!task.isSuccessful()) {
                    return;
                }
                Long defaultId = task.getResult().getLong("defaultAddressId");
                if (defaultId != null && defaultId.intValue() == address.getId()) {
                    userRef().update("defaultAddressId", FieldValue.delete());
                }
            }
        });
    }

    public void deleteAddress(int addressId) {
        userRef().collection("addresses").document(String.valueOf(addressId)).delete();
    }

    public void getAllAddresses(final AddressesCallback callback) {
        userRef().get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(Task<DocumentSnapshot> task) {
                if (!task.isSuccessful()) {
                    showError(task.getException());
                    return;
                }
                loadList(task.getResult().getLong("defaultAddressId"), callback);
            }
        });
    }

    private void loadList(final Long defaultId, final AddressesCallback callback) {
        userRef().collection("addresses").orderBy("createdAt", Query.Direction.ASCENDING).get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(Task<QuerySnapshot> task) {
                        if (!task.isSuccessful()) {
                            showError(task.getException());
                            return;
                        }
                        ArrayList<Address> list = new ArrayList<>();
                        for (DocumentSnapshot doc : task.getResult().getDocuments()) {
                            int id = doc.getLong("id").intValue();
                            list.add(new Address(id,
                                    doc.getString("label"),
                                    doc.getString("fullName"),
                                    doc.getString("street"),
                                    doc.getString("city"),
                                    doc.getString("phone"),
                                    defaultId != null && defaultId.intValue() == id));
                        }
                        callback.onAddressesLoaded(list);
                    }
                });
    }

    // الافتراضي، وإن لم يوجد فأول عنوان
    public void getDefaultAddress(final DefaultAddressCallback callback) {
        getAllAddresses(new AddressesCallback() {
            @Override
            public void onAddressesLoaded(ArrayList<Address> addresses) {
                Address result = addresses.isEmpty() ? null : addresses.get(0);
                for (Address address : addresses) {
                    if (address.isDefault()) {
                        result = address;
                    }
                }
                callback.onAddressLoaded(result);
            }
        });
    }

    private void showError(Exception e) {
        Toast.makeText(context, e.getMessage(), Toast.LENGTH_LONG).show();
    }
}