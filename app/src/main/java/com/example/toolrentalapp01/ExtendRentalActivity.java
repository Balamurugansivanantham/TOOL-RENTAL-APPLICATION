package com.example.toolrentalapp01;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class ExtendRentalActivity extends AppCompatActivity {

    EditText additionalDaysInput;
    TextView updatedAmountText;
    Button updateButton;

    double dailyRate = 150.0; // You can fetch from DB or intent
    double totalUpdated = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_extend_rental);

        additionalDaysInput = findViewById(R.id.additional_days);
        updatedAmountText = findViewById(R.id.updated_amount);
        updateButton = findViewById(R.id.update_rental_button);

        updateButton.setOnClickListener(v -> {
            String daysStr = additionalDaysInput.getText().toString();
            if (!daysStr.isEmpty()) {
                int days = Integer.parseInt(daysStr);
                totalUpdated = dailyRate * days;
                updatedAmountText.setText("Additional Rent: Rs " + totalUpdated);
                Toast.makeText(this, "Rental Extended!", Toast.LENGTH_SHORT).show();
                // Optionally update DB here
            } else {
                Toast.makeText(this, "Enter number of days", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
