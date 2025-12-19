package com.example.toolrentalapp01;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class UserListActivity extends AppCompatActivity {

    ListView usersListView;
    ArrayList<String> users;
    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_list);

        usersListView = findViewById(R.id.users_list_view);

        users = new ArrayList<>();
        users.add("user1@example.com");
        users.add("user2@example.com");
        users.add("user3@example.com");

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, users);
        usersListView.setAdapter(adapter);
    }
}
