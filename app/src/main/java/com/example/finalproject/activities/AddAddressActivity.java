package com.example.finalproject;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddAddressActivity extends AppCompatActivity {

    private EditText etFullName, etStreetAddress, etCity, etPhoneNumber;
    private RadioGroup radioGroupLabel;
    private CheckBox cbSetDefault;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_address);

        ImageView btnBack = findViewById(R.id.btnBack);
        Button btnSaveAddress = findViewById(R.id.btnSaveAddress);

        etFullName = findViewById(R.id.etFullName);
        etStreetAddress = findViewById(R.id.etStreetAddress);
        etCity = findViewById(R.id.etCity);
        etPhoneNumber = findViewById(R.id.etPhoneNumber);
        radioGroupLabel = findViewById(R.id.radioGroupLabel);
        cbSetDefault = findViewById(R.id.cbSetDefault);

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        btnSaveAddress.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String fullName = etFullName.getText().toString().trim();
                String streetAddress = etStreetAddress.getText().toString().trim();
                String city = etCity.getText().toString().trim();
                String phoneNumber = etPhoneNumber.getText().toString().trim();

                if (fullName.isEmpty() || streetAddress.isEmpty() || city.isEmpty() || phoneNumber.isEmpty()) {
                    Toast.makeText(getApplicationContext(), "Please fill all fields", Toast.LENGTH_SHORT).show();
                    return;
                }

                int selectedLabelId = radioGroupLabel.getCheckedRadioButtonId();
                String label = "Home";
                if (selectedLabelId == R.id.radioWork) {
                    label = "Work";
                } else if (selectedLabelId == R.id.radioOther) {
                    label = "Other";
                }

                boolean isDefault = cbSetDefault.isChecked();

                // TODO: حفظ العنوان فعلياً (قاعدة بيانات أو API) لاحقاً
                Toast.makeText(getApplicationContext(), "Address saved successfully!", Toast.LENGTH_SHORT).show();

                finish();
            }
        });
    }
}