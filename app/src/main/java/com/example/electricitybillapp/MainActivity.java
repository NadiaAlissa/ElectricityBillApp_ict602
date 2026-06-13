package com.example.electricitybillapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Spinner month;
    EditText unit;
    SeekBar rebate;
    TextView rebateText, result;
    DBHelper db;

    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_main);

        month = findViewById(R.id.month);
        unit = findViewById(R.id.unit);
        rebate = findViewById(R.id.rebate);
        rebateText = findViewById(R.id.rebateText);
        result = findViewById(R.id.result);
        db = new DBHelper(this);

        String[] months = {"Jan","Feb","Mar","Apr","May","Jun",
                "Jul","Aug","Sep","Oct","Nov","Dec"};

        month.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, months));

        rebate.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
                rebateText.setText("Rebate: " + i + "%");
            }
            public void onStartTrackingTouch(SeekBar seekBar) {}
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        findViewById(R.id.calcBtn).setOnClickListener(v -> calculate());

        findViewById(R.id.viewList).setOnClickListener(v ->
                startActivity(new Intent(this, ListActivity.class)));
    }

    private void calculate() {

        if(unit.getText().toString().isEmpty()){
            unit.setError("Enter units");
            return;
        }

        int u = Integer.parseInt(unit.getText().toString());

        if(u < 1 || u > 1000){
            unit.setError("Enter between 1 - 1000");
            return;
        }

        int r = rebate.getProgress();
        String m = month.getSelectedItem().toString();

        double total;

        if (u <= 200) total = u * 0.218;
        else if (u <= 300) total = 200*0.218 + (u-200)*0.334;
        else if (u <= 600) total = 200*0.218 + 100*0.334 + (u-300)*0.516;
        else total = 200*0.218 + 100*0.334 + 300*0.516 + (u-600)*0.546;

        double finalCost = total - (total * r / 100);

        result.setText("Total: RM " + total + "\nFinal: RM " + finalCost);

        db.insert(m, u, total, r, finalCost);
    }

    public void goAbout(View v) {
        Intent intent = new Intent(this, AboutActivity.class);
        startActivity(intent);
    }
}