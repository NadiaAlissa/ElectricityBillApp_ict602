package com.example.electricitybillapp;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    TextView txtMonth, txtUnits, txtTotal, txtRebate, txtFinal;
    Button btnDelete, btnEdit;
    DBHelper db;
    int recordId;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_detail);

        txtMonth = findViewById(R.id.txtMonth);
        txtUnits = findViewById(R.id.txtUnits);
        txtTotal = findViewById(R.id.txtTotal);
        txtRebate = findViewById(R.id.txtRebate);
        txtFinal = findViewById(R.id.txtFinal);
        btnDelete = findViewById(R.id.btnDelete);
        btnEdit = findViewById(R.id.btnEdit);

        db = new DBHelper(this);

        recordId = getIntent().getIntExtra("id", -1);

        if (recordId == -1) {
            Toast.makeText(this, "Error loading data", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        loadData();

        btnDelete.setOnClickListener(v -> {
            db.deleteData(recordId);
            Toast.makeText(this, "Deleted", Toast.LENGTH_SHORT).show();
            finish();
        });

        btnEdit.setOnClickListener(v -> {
            Intent i = new Intent(this, EditActivity.class);
            i.putExtra("id", recordId);
            startActivity(i);
        });
    }

    private void loadData() {

        Cursor c = db.getById(recordId);

        if (c.moveToFirst()) {
            txtMonth.setText("Month: " + c.getString(1));
            txtUnits.setText("Units: " + c.getInt(2));
            txtTotal.setText("Total: RM " + c.getDouble(3));
            txtRebate.setText("Rebate: " + c.getInt(4) + "%");
            txtFinal.setText("Final: RM " + c.getDouble(5));
        }

        c.close();
    }
}