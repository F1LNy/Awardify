package com.example.Awardify.Model;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class Nomination implements Serializable {
    @SerializedName("award")
    private Award award;
    @SerializedName("title")
    private String title;

    public Award getAward() {
        return award;
    }

    public String getTitle() {
        return title;
    }
}
