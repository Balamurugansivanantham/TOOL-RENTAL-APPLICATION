package com.example.toolrentalapp01;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AdminRegisterActivity extends AppCompatActivity {

    EditText usernameInput, passwordInput;
    Button registerBtn;
    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.admin_register);

        usernameInput = findViewById(R.id.admin_username);
        passwordInput = findViewById(R.id.admin_password);
        registerBtn = findViewById(R.id.register_admin_btn);
        dbHelper = new DatabaseHelper(this);

        registerBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = usernameInput.getText().toString().trim();
                String password = passwordInput.getText().toString().trim();

                if (username.isEmpty() || password.isEmpty()) {
                    Toast.makeText(AdminRegisterActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                } else {
                    boolean success = dbHelper.registerAdmin(username, password);
                    if (success) {
                        Toast.makeText(AdminRegisterActivity.this, "Registration Successful!", Toast.LENGTH_SHORT).show();
                        finish(); // Back to login
                    } else {
                        Toast.makeText(AdminRegisterActivity.this, "Admin already exists or registration failed!", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });
    }
}
