package com.example.payflow.app.models;

public class Transaction {
    public final String name;
    public final String date;
    public final String amount;
    public final boolean isCredit;
    public final int iconResId;
    public final int iconBgResId;
    public final int iconTint;

    public Transaction(String name, String date, String amount, boolean isCredit,
                       int iconResId, int iconBgResId, int iconTint) {
        this.name = name;
        this.date = date;
        this.amount = amount;
        this.isCredit = isCredit;
        this.iconResId = iconResId;
        this.iconBgResId = iconBgResId;
        this.iconTint = iconTint;
    }
}
