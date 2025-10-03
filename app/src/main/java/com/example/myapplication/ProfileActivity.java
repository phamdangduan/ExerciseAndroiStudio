package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    private ImageButton buttonBack;
    private ImageButton buttonSettings;
    private TextView textViewProfileName;
    private TextView textViewEmail;
    private TextView textViewPhone;
    private TextView textViewSkype;
    private TextView textViewWeb;
    private TextView textViewFriendsCount;
    private TextView textViewFollowersCount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // Khởi tạo các views
        buttonBack = findViewById(R.id.buttonBack);
        buttonSettings = findViewById(R.id.buttonSettings);
        textViewProfileName = findViewById(R.id.textViewProfileName);
        textViewEmail = findViewById(R.id.textViewEmail);
        textViewPhone = findViewById(R.id.textViewPhone);
        textViewSkype = findViewById(R.id.textViewSkype);
        textViewWeb = findViewById(R.id.textViewWeb);
        textViewFriendsCount = findViewById(R.id.textViewFriendsCount);
        textViewFollowersCount = findViewById(R.id.textViewFollowersCount);

        // Thiết lập dữ liệu mẫu
        textViewProfileName.setText("Profile Name");
        textViewEmail.setText("phamdangduan@gmail");
        textViewPhone.setText("+84 777862705");
        textViewSkype.setText("duan");
        textViewWeb.setText("cssauthor.com/");
        textViewFriendsCount.setText("125");
        textViewFollowersCount.setText("250");

        // Thiết lập các sự kiện click
        setupClickListeners();
    }

    private void setupClickListeners() {
        // Nút Back - quay lại màn hình trước
        buttonBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        // Nút Settings - quay về màn hình Login
        buttonSettings.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Tạo Intent để chuyển về MainActivity (Login)
                Intent intent = new Intent(ProfileActivity.this, MainActivity.class);
                // Xóa tất cả activity trước đó trong stack
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            }
        });
    }
}