package com.example.toolrentalapp01;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.HashMap;

public class FourthActivity extends AppCompatActivity {

    private HashMap<String, Double> rentalRates;
    private double selectedRentalRate = 0.0;
    private Spinner toolSpinner;
    private EditText rentalDaysInput;
    private TextView totalRentTextView;
    private Button submitOrderButton, extendRentalButton;
    private double totalAmount = 0.0;
    private String selectedTool = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fourthpage);

        toolSpinner = findViewById(R.id.tool_spinner);
        rentalDaysInput = findViewById(R.id.rental_days);
        totalRentTextView = findViewById(R.id.total_rent);
        submitOrderButton = findViewById(R.id.submit_order);
        extendRentalButton = findViewById(R.id.extend_rental); // make sure this button exists in your XML

        // Set tool rates
        rentalRates = new HashMap<>();
        rentalRates.put("Tool A", 150.0);
        rentalRates.put("Tool B", 200.0);
        rentalRates.put("Tool C", 500.0);
        rentalRates.put("Tool D", 50.0);

        // Populate spinner
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, new ArrayList<>(rentalRates.keySet()));
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        toolSpinner.setAdapter(adapter);

        toolSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedTool = parent.getItemAtPosition(position).toString();
                selectedRentalRate = rentalRates.get(selectedTool);
                calculateTotal();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                selectedTool = "";
                selectedRentalRate = 0.0;
                calculateTotal();
            }
        });

        rentalDaysInput.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void afterTextChanged(Editable s) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculateTotal();
            }
        });

        submitOrderButton.setOnClickListener(v -> {
            if (selectedTool.isEmpty()) {
                Toast.makeText(this, "Please select a tool", Toast.LENGTH_SHORT).show();
                return;
            }

            if (rentalDaysInput.getText().toString().isEmpty()) {
                Toast.makeText(this, "Please enter rental days", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(FourthActivity.this, PaymentActivity.class);
            intent.putExtra("total_amount", totalAmount);
            intent.putExtra("tool_name", selectedTool);
            intent.putExtra("rental_days", Integer.parseInt(rentalDaysInput.getText().toString()));
            startActivity(intent);
        });

        extendRentalButton.setOnClickListener(v -> {
            Intent intent = new Intent(FourthActivity.this, ExtendRentalActivity.class);
            intent.putExtra("tool_name", selectedTool);
            intent.putExtra("rate", selectedRentalRate);
            startActivity(intent);
        });
    }

    private void calculateTotal() {
        String daysStr = rentalDaysInput.getText().toString();
        int days = 0;
        try {
            days = Integer.parseInt(daysStr);
        } catch (NumberFormatException ignored) {}

        totalAmount = selectedRentalRate * days;
        totalRentTextView.setText("Total Rent: Rs " + String.format("%.2f", totalAmount));
    }
}
