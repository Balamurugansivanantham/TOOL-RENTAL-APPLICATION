package com.example.toolrentalapp01;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

import com.example.toolrentalapp01.FourthActivity;
import com.example.toolrentalapp01.R;

public class SecondActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.secondpage);

        // Find all buttons
        Button buttonOrder1 = findViewById(R.id.buttonOrder1);
        Button buttonOrder2 = findViewById(R.id.buttonOrder2);
        Button buttonOrder3 = findViewById(R.id.buttonOrder3);
        Button buttonOrder4 = findViewById(R.id.buttonOrder4);

        // Set click listeners for each button
        View.OnClickListener orderClickListener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(SecondActivity.this, FourthActivity.class);
                startActivity(intent);
            }
        };

        buttonOrder1.setOnClickListener(orderClickListener);
        buttonOrder2.setOnClickListener(orderClickListener);
        buttonOrder3.setOnClickListener(orderClickListener);
        buttonOrder4.setOnClickListener(orderClickListener);
    }
}
