package com.example.toolrentalapp01;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class FirstActivity extends AppCompatActivity {

    CheckBox checkBoxFarming;
    CheckBox checkBoxConstruction; // New CheckBox for Construction
    Button buttonSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.firstpage); // Ensure this matches your XML file

        checkBoxFarming = findViewById(R.id.checkBox_farming);
        checkBoxConstruction = findViewById(R.id.checkBox_construction); // Initialize the new CheckBox
        buttonSubmit = findViewById(R.id.button_submit);

        buttonSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (checkBoxFarming.isChecked()) {
                    // Navigate to SecondActivity when "FARMING TOOL" is selected
                    Intent intent = new Intent(FirstActivity.this, SecondActivity.class);
                    startActivity(intent);
                } else if (checkBoxConstruction.isChecked()) {
                    // Navigate to ThirdActivity when "CONSTRUCTION TOOL" is selected
                    Intent intent = new Intent(FirstActivity.this, ThirdActivity.class);
                    startActivity(intent);
                } else {
                    // Show a message if neither checkbox is selected
                    Toast.makeText(FirstActivity.this, "Please select a tool type to proceed.", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}