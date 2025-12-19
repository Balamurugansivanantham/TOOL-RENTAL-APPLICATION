package com.example.toolrentalapp01;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class AdminDashboardActivity extends AppCompatActivity {

    TextView welcomeText;
    Button viewUsersBtn, manageToolsBtn, viewOrdersBtn, viewPaymentsBtn, logoutBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.admindashboard);

        // Initialize Views
        welcomeText = findViewById(R.id.admin_welcome);
        viewUsersBtn = findViewById(R.id.manage_users_btn);
        manageToolsBtn = findViewById(R.id.manage_tools_btn);
        viewOrdersBtn = findViewById(R.id.view_orders_btn);
        viewPaymentsBtn = findViewById(R.id.view_payments_btn); // ✅ new button in XML
        logoutBtn = findViewById(R.id.logout_btn);

        // Set welcome text
        String adminName = getIntent().getStringExtra("admin_name");
        if (adminName != null && !adminName.isEmpty()) {
            welcomeText.setText("Welcome, " + adminName);
        } else {
            welcomeText.setText("Welcome, Admin");
        }

        // Button Listeners
        manageToolsBtn.setOnClickListener(v ->
                startActivity(new Intent(AdminDashboardActivity.this, ManageToolsActivity.class))
        );

        viewUsersBtn.setOnClickListener(v ->
                startActivity(new Intent(AdminDashboardActivity.this, UserListActivity.class))
        );

        viewOrdersBtn.setOnClickListener(v ->
                startActivity(new Intent(AdminDashboardActivity.this, OrderListActivity.class))
        );

        viewPaymentsBtn.setOnClickListener(v ->
                startActivity(new Intent(AdminDashboardActivity.this, PaymentHistoryActivity.class))
        );

        logoutBtn.setOnClickListener(v -> {
            startActivity(new Intent(AdminDashboardActivity.this, LoginActivity.class));
            finish();
        });
    }
}
