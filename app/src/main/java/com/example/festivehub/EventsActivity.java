package com.example.festivehub;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import java.util.ArrayList;
import java.util.List;

public class EventsActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private EventAdapter adapter;
    private List<Event> eventList;
    private List<Event> filteredList;
    private EditText searchEditText;
    private ChipGroup categoryChipGroup;
    private String selectedCategory = "All";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_events);

        recyclerView = findViewById(R.id.eventsRecyclerView);
        searchEditText = findViewById(R.id.searchEditText);
        categoryChipGroup = findViewById(R.id.categoryChipGroup);
        initData();

        adapter = new EventAdapter(filteredList, event -> {
            Intent intent = new Intent(EventsActivity.this, EventDetailActivity.class);
            intent.putExtra("event", event);
            startActivity(intent);
        });
        
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        searchEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filter(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        categoryChipGroup.setOnCheckedStateChangeListener((group, checkedIds) -> {
            if (checkedIds.isEmpty()) {
                selectedCategory = "All";
            } else {
                Chip chip = findViewById(checkedIds.get(0));
                if (chip != null) {
                    selectedCategory = chip.getText().toString();
                }
            }
            filter(searchEditText.getText().toString());
        });
    }

    private void initData() {
        eventList = new ArrayList<>();
        eventList.add(new Event("Music Fest 2024", "Music", "Downtown Park", "Oct 20", R.drawable.headphone));
        eventList.add(new Event("Tech Conference", "Tech", "Convention Center", "Nov 5", R.drawable.headphone));
        eventList.add(new Event("Art Exhibition", "Art", "City Gallery", "Oct 25", R.drawable.headphone));
        eventList.add(new Event("Food Carnival", "Food", "Street Plaza", "Dec 12", R.drawable.headphone));
        eventList.add(new Event("Rock Night", "Music", "Stadium", "Oct 30", R.drawable.headphone));
        
        filteredList = new ArrayList<>(eventList);
    }

    private void filter(String query) {
        filteredList.clear();
        for (Event event : eventList) {
            boolean matchesSearch = event.getName().toLowerCase().contains(query.toLowerCase());
            boolean matchesCategory = selectedCategory.equals("All") || event.getCategory().equals(selectedCategory);
            
            if (matchesSearch && matchesCategory) {
                filteredList.add(event);
            }
        }
        adapter.notifyDataSetChanged();
    }
}
