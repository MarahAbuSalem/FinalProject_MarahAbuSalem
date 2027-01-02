package com.example.finalproject.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.finalproject.R;
import com.example.finalproject.models.Address;
import com.example.finalproject.models.MyOrder;
import com.example.finalproject.utils.AddressManager;
import com.example.finalproject.utils.OrderManager;
import com.example.finalproject.models.CartItem;
import com.example.finalproject.db.CartDB;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Random;

public class CheckoutActivity extends AppCompatActivity {

    ImageView btnBack;
    TextView tvChangeAddress;
    TextView tvName, tvAddress, tvPhone;
    ImageView imgCash, imgCard, imgPaypal;
    LinearLayout layoutCash, layoutCard, layoutPaypal;
    TextView tvSubtotal, tvShipping, tvTotal;
    Button btnPlaceOrder;

    CartDB cartDB;

    double subtotal = 0.0;
    double shipping = 10.00;
    double total = 0.0;
    int itemCount = 1;
    String selectedPaymentMethod = "Cash on Delivery";

    AddressManager addressManager;
    OrderManager orderManager;
    Address currentAddress;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_checkout);

        addressManager = new AddressManager(this);
        orderManager = new OrderManager(this);

        cartDB = new CartDB(this);

        initViews();
        receivePricesAndCalculate();
        loadUserAndAddressData();
        setupClickListeners();
    }

    private void initViews() {
        btnBack = findViewById(R.id.iv_back);
        tvChangeAddress = findViewById(R.id.tv_change_address);
        tvName = findViewById(R.id.tv_user_name);
        tvAddress = findViewById(R.id.tv_address_details);
        tvPhone = findViewById(R.id.tv_phone_number);

        imgCash = findViewById(R.id.iv_cash);
        imgCard = findViewById(R.id.iv_card);
        imgPaypal = findViewById(R.id.iv_paypal);

        layoutCash = findViewById(R.id.payment_cash);
        layoutCard = findViewById(R.id.payment_credit_card);
        layoutPaypal = findViewById(R.id.payment_paypal);

        // ملاحظة: هالـ IDs مطابقة تماماً لملف XML (tv_summary_subtotal وليس tv_subtotal)
        tvSubtotal = findViewById(R.id.tv_summary_subtotal);
        tvShipping = findViewById(R.id.tv_summary_shipping);
        tvTotal = findViewById(R.id.tv_summary_total);

        btnPlaceOrder = findViewById(R.id.btn_place_order);
    }

    // استقبال الأسعار الحقيقية القادمة من صفحة Cart أو Product Details
    private void receivePricesAndCalculate() {
        Intent intent = getIntent();
        if (intent != null) {
            subtotal = intent.getDoubleExtra("subtotal_price", 0.0);
            shipping = intent.getDoubleExtra("shipping_price", 10.00);
            itemCount = intent.getIntExtra("item_count", 1);
        }

        total = subtotal + shipping;

        tvSubtotal.setText(String.format(Locale.US,"$%.2f", subtotal));
        tvShipping.setText(String.format(Locale.US,"$%.2f", shipping));
        tvTotal.setText(String.format(Locale.US,"$%.2f", total));
    }

    // عرض بيانات المستخدم والعنوان الحقيقية بدل النصوص الثابتة
    private void loadUserAndAddressData() {
        addressManager.getDefaultAddress(new AddressManager.DefaultAddressCallback() {
            @Override
            public void onAddressLoaded(Address address) {
                currentAddress = address;

                if (currentAddress != null) {
                    tvName.setText(currentAddress.getFullName());
                    tvAddress.setText(currentAddress.getStreetAddress() + ", " + currentAddress.getCity());
                    tvPhone.setText(currentAddress.getPhoneNumber());
                } else {
                    FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
                    String userName = user != null ? user.getDisplayName() : null;
                    tvName.setText(userName != null && !userName.isEmpty() ? userName : getString(R.string.guest_user));
                    tvAddress.setText(getString(R.string.msg_no_address));
                    tvPhone.setText(getString(R.string.msg_add_phone));
                }
            }
        });
    }

    private void setupClickListeners() {
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        // زر Change: ينقل المستخدم فعلياً لصفحة My Addresses لإدارة عناوينه الحقيقية
        tvChangeAddress.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(CheckoutActivity.this, MyAddressesActivity.class);
                startActivity(intent);
            }
        });

        layoutCash.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectPaymentMethod("cash");
            }
        });

        layoutCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectPaymentMethod("card");
            }
        });

        layoutPaypal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectPaymentMethod("paypal");
            }
        });

        btnPlaceOrder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (currentAddress == null) {
                    Toast.makeText(CheckoutActivity.this, R.string.msg_add_address_first, Toast.LENGTH_SHORT).show();
                    return;
                }

                if (subtotal <= 0) {
                    Toast.makeText(CheckoutActivity.this, R.string.cart_empty, Toast.LENGTH_SHORT).show();
                    return;
                }

                // إنشاء الطلب الفعلي وحفظه
                createAndSaveOrder();

                // مسح السلة بعد نجاح الطلب مباشرة
                cartDB.clearCart();

                // الانتقال الفعلي لصفحة نجاح الطلب
                Intent intent = new Intent(CheckoutActivity.this, OrderSuccessActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }

    private void selectPaymentMethod(String method) {
        imgCash.setImageResource(R.drawable.ic_radio_off);
        imgCard.setImageResource(R.drawable.ic_radio_off);
        imgPaypal.setImageResource(R.drawable.ic_radio_off);

        switch (method) {
            case "cash":
                imgCash.setImageResource(R.drawable.ic_radio_on);
                selectedPaymentMethod = "Cash on Delivery";
                break;

            case "card":
                imgCard.setImageResource(R.drawable.ic_radio_on);
                selectedPaymentMethod = "Credit Card";
                break;

            case "paypal":
                imgPaypal.setImageResource(R.drawable.ic_radio_on);
                selectedPaymentMethod = "PayPal";
                break;
        }
    }

    // إنشاء كائن MyOrder حقيقي بناءً على بيانات الطلب الفعلية وحفظه عبر OrderManager
    private void createAndSaveOrder() {
        int newId = generateId();
        String orderId = generateOrderId();
        String orderDate = getCurrentDate();

        MyOrder newOrder = new MyOrder(
                newId,
                orderId,
                orderDate,
                getProductsText(),
                selectedPaymentMethod,
                subtotal,
                total,
                itemCount,
                "Processing",
                R.drawable.ic_orders
        );

        orderManager.addOrder(newOrder);
    }

    private String getProductsText() {
        String text = "";
        for (CartItem item : cartDB.getAllItems()) {
            if (!text.isEmpty()) {
                text += "\n";
            }
            text += item.getName() + " x" + item.getQuantity();
        }
        return text;
    }

    private int generateId() {
        return (int) System.currentTimeMillis();
    }

    private String generateOrderId() {
        Random random = new Random();
        int randomNum = 100000 + random.nextInt(900000);
        return "NM" + randomNum;
    }

    private String getCurrentDate() {
        SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, yyyy", Locale.ENGLISH);
        return sdf.format(new Date());
    }

    @Override
    protected void onResume() {
        super.onResume();
        // تحديث بيانات العنوان تلقائياً لو المستخدم رجع من صفحة My Addresses بعد تعديل/إضافة عنوان
        loadUserAndAddressData();
    }
}