package com.example.festivehub;

import java.io.Serializable;

public class Event implements Serializable {
    private String name;
    private String category;
    private String location;
    private String date;
    private int imageResId;

    public Event(String name, String category, String location, String date, int imageResId) {
        this.name = name;
        this.category = category;
        this.location = location;
        this.date = date;
        this.imageResId = imageResId;
    }

    public String getName() { return name; }
    public String getCategory() { return category; }
    public String getLocation() { return location; }
    public String getDate() { return date; }
    public int getImageResId() { return imageResId; }
}
