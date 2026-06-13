package com.example.electricitybillapp;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.TextView;


public class AboutActivity extends AppCompatActivity {

    TextView link;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_about);

        // ✅ Find GitHub TextView
        TextView link = findViewById(R.id.link);

        // ✅ Make it clickable
        link.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW,
                    Uri.parse("https://github.com/YOUR_USERNAME/YOUR_PROJECT"));

            startActivity(intent);
        });
    }
}