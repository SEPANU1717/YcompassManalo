package com.example.payflow.app.models;

public class BannerItem {
    public final String tag;
    public final String title;
    public final String subtitle;
    public final int backgroundColor;

    public BannerItem(int backgroundColor, String tag, String title, String subtitle) {
        this.backgroundColor = backgroundColor;
        this.tag = tag;
        this.title = title;
        this.subtitle = subtitle;
    }
}
