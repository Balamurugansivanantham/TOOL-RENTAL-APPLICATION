package com.example.toolrentalapp01;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class PaymentHistoryActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    PaymentAdapter paymentAdapter;
    DatabaseHelper databaseHelper;
    List<Payment> paymentList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment_history);

        recyclerView = findViewById(R.id.payment_recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        databaseHelper = new DatabaseHelper(this);
        paymentList = databaseHelper.getAllPayments();

        paymentAdapter = new PaymentAdapter(paymentList);
        recyclerView.setAdapter(paymentAdapter);
    }
}
