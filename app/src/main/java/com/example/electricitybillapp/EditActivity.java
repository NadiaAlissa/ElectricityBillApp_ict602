package com.example.electricitybillapp;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class EditActivity extends AppCompatActivity {

    EditText editUnit, editRebate;
    Button btnSave;
    DBHelper db;
    int recordId;
    String month;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_edit);

        editUnit = findViewById(R.id.editUnit);
        editRebate = findViewById(R.id.editRebate);
        btnSave = findViewById(R.id.btnSave);

        db = new DBHelper(this);
        recordId = getIntent().getIntExtra("id", -1);

        loadData();

        btnSave.setOnClickListener(v -> updateData());
    }

    private void loadData(){
        Cursor c = db.getById(recordId); // ✅ FIXED

        if(c.moveToFirst()){
            month = c.getString(1);
            editUnit.setText(String.valueOf(c.getInt(2)));
            editRebate.setText(String.valueOf(c.getInt(4)));
        }

        c.close();
    }

    private void updateData(){

        if(editUnit.getText().toString().isEmpty() ||
                editRebate.getText().toString().isEmpty()){
            Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        int unit = Integer.parseInt(editUnit.getText().toString());
        int rebate = Integer.parseInt(editRebate.getText().toString());

        double total;

        if (unit <= 200) total = unit * 0.218;
        else if (unit <= 300) total = 200*0.218 + (unit-200)*0.334;
        else if (unit <= 600) total = 200*0.218 + 100*0.334 + (unit-300)*0.516;
        else total = 200*0.218 + 100*0.334 + 300*0.516 + (unit-600)*0.546;

        double finalCost = total - (total * rebate / 100);

        db.updateData(recordId, month, unit, total, rebate, finalCost);

        Toast.makeText(this, "Updated ✅", Toast.LENGTH_SHORT).show();

        finish();
    }
}