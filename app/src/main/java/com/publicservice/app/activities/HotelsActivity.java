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

public class HotelsActivity extends AppCompatActivity {

    // ── Data ────────────────────────────────────────────────────────────────
    private static final List<ContactItem> HOTELS = Arrays.asList(
        new ContactItem(
            "Flame and Coal Hotel",
            "0333 9200241",
            "Restaurant & Hotel",
            "03339200241"
        ),
        new ContactItem(
            "Frichicks",
            "(067) 3773034",
            "Fast Food",
            "0673773034"
        ),
        new ContactItem(
            "Pizza Online",
            "0329 3009999",
            "Pizza Delivery",
            "03293009999"
        ),
        new ContactItem(
            "Pizza & Go",
            "0300 0870660",
            "Pizza & Fast Food",
            "03000870660"
        )
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hotels);

        // ── Toolbar ─────────────────────────────────────────────────────────
        Toolbar toolbar = findViewById(R.id.toolbar_hotels);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Hotels & Restaurants");
        }

        // ── RecyclerView ────────────────────────────────────────────────────
        RecyclerView recyclerView = findViewById(R.id.rv_hotels);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Brand colour: Purple #6A1B9A
        int accentColor = Color.parseColor("#6A1B9A");
        recyclerView.setAdapter(new ContactAdapter(this, HOTELS, accentColor));
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
