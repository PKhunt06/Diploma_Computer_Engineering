
package com.example.p_16;

public class Item {

    private String title;
    private String description;
    private int imageRes;

    // Constructor
    public Item(String title, String description, int imageRes) {
        this.title = title;
        this.description = description;
        this.imageRes = imageRes;
    }

    // Getters
    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public int getImageRes() {
        return imageRes;
    }
}
