package com.example.festivehub;

import android.content.Intent;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    TextView name_M;
    Button logout_m, delete_m, profile_m, events_m;
    SQLiteDatabase db;
    SharedPreferences sp;
    RecyclerView bannerRecyclerView;
    BannerAdapter bannerAdapter;
    List<Event> eventList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        db = openOrCreateDatabase(ConstatSP.DataB, MODE_PRIVATE, null);
        sp = getSharedPreferences(ConstatSP.DataB, MODE_PRIVATE);

        String userTable = "CREATE TABLE IF NOT EXISTS user(userId INTEGER PRIMARY KEY AUTOINCREMENT, name VARCHAR(30), email VARCHAR(30), contact VARCHAR(10), password VARCHAR(30))";
        db.execSQL(userTable);

        name_M = findViewById(R.id.main_name);
        logout_m = findViewById(R.id.logout);
        delete_m = findViewById(R.id.delete_btn);
        profile_m = findViewById(R.id.profile);
        events_m = findViewById(R.id.events);
        bannerRecyclerView = findViewById(R.id.bannerRecyclerView);

        name_M.setText(sp.getString(ConstatSP.name, "User"));

        initBanner();


        profile_m.setOnClickListener(view -> {
            startActivity(new Intent(MainActivity.this, Profile.class));
        });

        events_m.setOnClickListener(view -> {
            startActivity(new Intent(MainActivity.this, EventsActivity.class));
        });
    }

    private void initBanner() {
        eventList = new ArrayList<>();
        eventList.add(new Event("Music Fest 2024", "Music", "Downtown Park", "Oct 20", R.drawable.headphone));
        eventList.add(new Event("Tech Conference", "Tech", "Convention Center", "Nov 5", R.drawable.headphone));
        eventList.add(new Event("Art Exhibition", "Art", "City Gallery", "Oct 25", R.drawable.headphone));
        eventList.add(new Event("Food Carnival", "Food", "Street Plaza", "Dec 12", R.drawable.headphone));
        eventList.add(new Event("Rock Night", "Music", "Stadium", "Oct 30", R.drawable.headphone));

        // Randomize the list for the banner
        List<Event> bannerList = new ArrayList<>(eventList);
        Collections.shuffle(bannerList);

        bannerAdapter = new BannerAdapter(bannerList);
        bannerRecyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        bannerRecyclerView.setAdapter(bannerAdapter);

        // Add snapping effect to the slider
        PagerSnapHelper snapHelper = new PagerSnapHelper();
        snapHelper.attachToRecyclerView(bannerRecyclerView);
    }
}
