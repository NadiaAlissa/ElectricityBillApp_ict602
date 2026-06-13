package com.example.electricitybillapp;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class ListActivity extends AppCompatActivity {

    ListView list;
    DBHelper db;
    ArrayList<String> data;
    ArrayList<Integer> ids;
    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_list);

        list = findViewById(R.id.listView);
        db = new DBHelper(this);

        data = new ArrayList<>();
        ids = new ArrayList<>();

        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, data);

        list.setAdapter(adapter);

        loadData();

        list.setOnItemClickListener((parent, view, position, id) -> {

            Intent i = new Intent(ListActivity.this, DetailActivity.class);
            i.putExtra("id", ids.get(position)); // ✅ IMPORTANT

            startActivity(i);
        });

    }

    private void loadData(){
        data.clear();
        ids.clear();

        Cursor c = db.getAll();

        while(c.moveToNext()){
            ids.add(c.getInt(0));
            data.add(c.getString(1) + " - RM " + c.getDouble(5));
        }

        adapter.notifyDataSetChanged();

        c.close();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData();
    }
}