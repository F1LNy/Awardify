package com.example.Awardify.Model;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class Award implements Serializable {
    @SerializedName("title")
    private String title;
    @SerializedName("year")
    private int year;

    public String getTitle() {
        return title;
    }

    public int getYear() {
        return year;
    }


}
