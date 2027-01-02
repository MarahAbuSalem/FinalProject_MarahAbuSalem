package com.example.finalproject.activities;

import android.widget.CompoundButton;
import androidx.appcompat.widget.SwitchCompat;
import com.google.firebase.auth.FirebaseAuth;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

import com.example.finalproject.R;

public class SettingActivity extends AppCompatActivity {

    private SwitchCompat btnDarkMode;
    private ImageView btnBack;
    RelativeLayout layoutAccountSettings, layoutNotificationSettings, layoutPrivacySecurity, layoutLanguage, layoutCurrency, layoutAbout;
    LinearLayout btnLogout;

    private static final String PREF_NAME = "app_settings";
    private static final String KEY_NIGHT_MODE = "is_night_mode";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_setting);

        initViews();
        setupClickListeners();
        setupDarkModeToggle();
    }

    private void initViews() {
        btnBack = findViewById(R.id.iv_back);
        btnDarkMode = findViewById(R.id.iv_dark_mode_switch);
        layoutAccountSettings = findViewById(R.id.item_account);
        layoutNotificationSettings = findViewById(R.id.item_notifications);
        layoutPrivacySecurity = findViewById(R.id.item_privacy);
        layoutLanguage = findViewById(R.id.item_language);
        layoutCurrency = findViewById(R.id.item_currency);
        layoutAbout = findViewById(R.id.item_about);
        btnLogout = findViewById(R.id.logout);
    }

    // --- 1. تفعيل وإيقاف الـ Dark Mode ---
    private void setupDarkModeToggle() {
        final SharedPreferences sharedPreferences = getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        btnDarkMode.setChecked(sharedPreferences.getBoolean(KEY_NIGHT_MODE, false));

        btnDarkMode.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                sharedPreferences.edit().putBoolean(KEY_NIGHT_MODE, isChecked).apply();
                AppCompatDelegate.setDefaultNightMode(isChecked
                        ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO);
            }
        });
    }

    private void setupClickListeners() {
        // زر الرجوع
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        // --- 2. تسجيل الخروج والرجوع لصفحة LoginActivity ---
        if (btnLogout != null) {
            btnLogout.setOnClickListener(v -> showLogoutConfirmationDialog());
        }

        // باقي الخيارات مع رسائل توضيحية بسيطة
        if (layoutAccountSettings != null) {
            layoutAccountSettings.setOnClickListener(v -> Toast.makeText(this, R.string.msg_account_settings, Toast.LENGTH_SHORT).show());
        }
        if (layoutNotificationSettings != null) {
            layoutNotificationSettings.setOnClickListener(v -> Toast.makeText(this, R.string.msg_notification_settings, Toast.LENGTH_SHORT).show());
        }
        if (layoutPrivacySecurity != null) {
            layoutPrivacySecurity.setOnClickListener(v -> Toast.makeText(this, R.string.msg_privacy, Toast.LENGTH_SHORT).show());
        }
        if (layoutLanguage != null) {
            layoutLanguage.setOnClickListener(v -> showLanguageDialog());
        }
        if (layoutCurrency != null) {
            layoutCurrency.setOnClickListener(v -> Toast.makeText(this, R.string.msg_currency, Toast.LENGTH_SHORT).show());
        }
        if (layoutAbout != null) {
            layoutAbout.setOnClickListener(v -> showAboutDialog());
        }
    }

    // --- نافذة تأكيد تسجيل الخروج ---
    private void showLogoutConfirmationDialog() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.dialog_logout_title)
                .setMessage(R.string.dialog_logout_message)
                .setPositiveButton(R.string.yes_btn, (dialog, which) -> performLogout())
                .setNegativeButton(R.string.cancel_btn, (dialog, which) -> dialog.dismiss())
                .show();
    }

    // --- تنفيذ عملية تسجيل الخروج بنجاح ---
    private void performLogout() {
        // 1. تسجيل الخروج من Firebase
        FirebaseAuth.getInstance().signOut();

        // 2. التوجيه لصفحة تسجيل الدخول وإغلاق باقي الشاشات
        Intent intent = new Intent(SettingActivity.this, Login.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK); // مسح سجل الشاشات السابقة
        startActivity(intent);
        finish();

        Toast.makeText(this, R.string.msg_logged_out, Toast.LENGTH_SHORT).show();
    }

    // --- نافذة حول التطبيق ---
    private void showAboutDialog() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.dialog_about_title)
                .setMessage(R.string.dialog_about_message)
                .setPositiveButton(R.string.ok_btn, (dialog, which) -> dialog.dismiss())
                .show();
    }
    private void showLanguageDialog() {
        String[] languages = {"English", "العربية"};
        new androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle(R.string.language)
                .setItems(languages, new android.content.DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(android.content.DialogInterface dialog, int which) {
                        String code = which == 0 ? "en" : "ar";
                        AppCompatDelegate.setApplicationLocales(
                                androidx.core.os.LocaleListCompat.forLanguageTags(code));
                    }
                })
                .show();
    }
}