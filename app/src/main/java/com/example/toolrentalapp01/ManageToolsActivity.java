package com.example.toolrentalapp01;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class ManageToolsActivity extends AppCompatActivity {

    ListView toolsListView;
    Button addToolBtn;
    ArrayList<String> tools;
    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_tools);

        toolsListView = findViewById(R.id.tools_list_view);
        addToolBtn = findViewById(R.id.add_tool_btn);

        tools = new ArrayList<>();
        tools.add("Hammer");
        tools.add("Drill Machine");
        tools.add("Ladder");

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, tools);
        toolsListView.setAdapter(adapter);

        addToolBtn.setOnClickListener(v -> {
            // In a real app, you'd open a dialog or another activity to add new tools
            tools.add("New Tool");
            adapter.notifyDataSetChanged();
        });
    }
}
