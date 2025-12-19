package com.example.toolrentalapp01;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import java.text.DateFormat;
import java.util.Date;

public class PaymentActivity extends AppCompatActivity {

    private TextView amountTextView, thankYouText;
    private RadioGroup paymentMethodGroup;
    private Spinner bankSpinner;
    private Button payNowButton;

    private double totalAmount = 0.0;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fifthpage);

        amountTextView = findViewById(R.id.textViewAmount);
        paymentMethodGroup = findViewById(R.id.radioGroupPayment);
        bankSpinner = findViewById(R.id.spinnerBanks);
        payNowButton = findViewById(R.id.buttonPayNow);
        thankYouText = findViewById(R.id.thank_you_message);
        dbHelper = new DatabaseHelper(this);

        totalAmount = getIntent().getDoubleExtra("total_amount", 0.0);
        amountTextView.setText("Amount: Rs " + String.format("%.2f", totalAmount));

        String[] banks = {"Select Bank", "SBI", "ICICI", "HDFC", "Axis", "Kotak"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, banks);
        bankSpinner.setAdapter(adapter);

        paymentMethodGroup.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.radioNetBanking) {
                bankSpinner.setVisibility(View.VISIBLE);
            } else {
                bankSpinner.setVisibility(View.GONE);
            }
        });

        payNowButton.setOnClickListener(v -> {
            int selectedId = paymentMethodGroup.getCheckedRadioButtonId();

            if (selectedId == R.id.radioNetBanking) {
                String selectedBank = bankSpinner.getSelectedItem().toString();
                if (selectedBank.equals("Select Bank")) {
                    Toast.makeText(this, "Please select a bank", Toast.LENGTH_SHORT).show();
                } else {
                    simulatePaymentSuccess("Net Banking - " + selectedBank);
                }

            } else if (selectedId == R.id.radioUPI) {
                startUpiPayment();

            } else if (selectedId == R.id.radioCOD) {
                simulatePaymentSuccess("Cash on Delivery");

            } else {
                Toast.makeText(this, "Please select a payment method", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void simulatePaymentSuccess(String method) {
        Toast.makeText(this, "Payment Successful via " + method, Toast.LENGTH_SHORT).show();
        thankYouText.setVisibility(View.VISIBLE);
        savePayment(String.valueOf(totalAmount), method, "Ref-" + System.currentTimeMillis());
    }

    private void savePayment(String amount, String method, String reference) {
        String date = DateFormat.getDateTimeInstance().format(new Date());
        boolean saved = dbHelper.insertPayment(amount, method, reference, date);
        if (saved) {
            Toast.makeText(this, "Payment recorded!", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Failed to save payment.", Toast.LENGTH_SHORT).show();
        }
    }

    private void startUpiPayment() {
        String upiId = "nikalnikalan@oksbi";
        String name = "Tool Rental";
        String note = "Tool Rental Payment";
        String amount = String.valueOf(totalAmount);

        Uri uri = Uri.parse("upi://pay")
                .buildUpon()
                .appendQueryParameter("pa", upiId)
                .appendQueryParameter("pn", name)
                .appendQueryParameter("tn", note)
                .appendQueryParameter("am", amount)
                .appendQueryParameter("cu", "INR")
                .build();

        Intent upiIntent = new Intent(Intent.ACTION_VIEW);
        upiIntent.setData(uri);
        Intent chooser = Intent.createChooser(upiIntent, "Pay with UPI");

        if (chooser.resolveActivity(getPackageManager()) != null) {
            startActivityForResult(chooser, 101);
        } else {
            Toast.makeText(this, "No UPI App found.", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 101) {
            if ((resultCode == RESULT_OK || resultCode == 11) && data != null) {
                String response = data.getStringExtra("response");
                if (response != null && response.toLowerCase().contains("success")) {
                    simulatePaymentSuccess("UPI Payment");
                } else {
                    Toast.makeText(this, "Transaction Failed or Cancelled", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(this, "Transaction Cancelled", Toast.LENGTH_SHORT).show();
            }
        }
        super.onActivityResult(requestCode, resultCode, data);
    }
}
