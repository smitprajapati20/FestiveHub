package com.example.festivehub;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class EventDetailActivity extends AppCompatActivity {

    private ImageView eventImage;
    private TextView eventName, eventCategory, eventDate, eventLocation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_event_detail);

        eventImage = findViewById(R.id.detailEventImage);
        eventName = findViewById(R.id.detailEventName);
        eventCategory = findViewById(R.id.detailEventCategory);
        eventDate = findViewById(R.id.detailEventDate);
        eventLocation = findViewById(R.id.detailEventLocation);

        Event event = (Event) getIntent().getSerializableExtra("event");
        if (event != null) {
            displayEventDetails(event);
        }
    }

    private void displayEventDetails(Event event) {
        eventName.setText(event.getName());
        eventCategory.setText(event.getCategory());
        eventDate.setText(event.getDate());
        eventLocation.setText(event.getLocation());
        eventImage.setImageResource(event.getImageResId());
    }
}
