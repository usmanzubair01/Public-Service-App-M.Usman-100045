package com.publicservice.app.activities;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.publicservice.app.R;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ── Service Cards ───────────────────────────────────────────────────
        CardView cardHospitals = findViewById(R.id.card_hospitals);
        CardView cardHotels    = findViewById(R.id.card_hotels);

        cardHospitals.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, HospitalsActivity.class));
            overridePendingTransition(android.R.anim.slide_in_left, android.R.anim.slide_out_right);
        });

        cardHotels.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, HotelsActivity.class));
            overridePendingTransition(android.R.anim.slide_in_left, android.R.anim.slide_out_right);
        });

        // ── Emergency Direct Dial Buttons ───────────────────────────────────
        CardView cardRescue    = findViewById(R.id.card_rescue);
        CardView cardFire      = findViewById(R.id.card_fire);
        CardView cardPolice    = findViewById(R.id.card_police);

        cardRescue.setOnClickListener(v -> dialNumber("1122"));
        cardFire.setOnClickListener(v   -> dialNumber("16"));
        cardPolice.setOnClickListener(v -> dialNumber("15"));
    }

    private void dialNumber(String number) {
        Intent intent = new Intent(Intent.ACTION_DIAL);
        intent.setData(Uri.parse("tel:" + number));
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            Toast.makeText(this, "No phone app found", Toast.LENGTH_SHORT).show();
        }
    }
}
