package com.publicservice.app.activities;

import android.graphics.Color;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.publicservice.app.R;
import com.publicservice.app.adapters.ContactAdapter;
import com.publicservice.app.models.ContactItem;

import java.util.Arrays;
import java.util.List;

public class HospitalsActivity extends AppCompatActivity {

    // ── Data ────────────────────────────────────────────────────────────────
    private static final List<ContactItem> HOSPITALS = Arrays.asList(
        new ContactItem(
            "Din Medical Complex",
            "(067) 3771174",
            "Burewala, Punjab",
            "0673771174"
        ),
        new ContactItem(
            "Burewala Hospital",
            "(067) 3352151",
            "Burewala, Punjab",
            "0673352151"
        ),
        new ContactItem(
            "Dr Imran Dogar Hospital",
            "0300 9424479",
            "Burewala, Punjab",
            "03009424479"
        ),
        new ContactItem(
            "Dr. Khalida Fayyaz Hospital",
            "0300 6999527",
            "Burewala, Punjab",
            "03006999527"
        )
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hospitals);

        // ── Toolbar ─────────────────────────────────────────────────────────
        Toolbar toolbar = findViewById(R.id.toolbar_hospitals);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Hospitals");
        }

        // ── RecyclerView ────────────────────────────────────────────────────
        RecyclerView recyclerView = findViewById(R.id.rv_hospitals);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Brand colour: Red #E53935
        int accentColor = Color.parseColor("#E53935");
        recyclerView.setAdapter(new ContactAdapter(this, HOSPITALS, accentColor));
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
