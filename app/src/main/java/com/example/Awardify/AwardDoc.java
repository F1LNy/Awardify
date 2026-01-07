package com.example.Awardify;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class AwardDoc implements Serializable {
    @SerializedName("nomination")
    private Nomination nomination;

    public Nomination getNomination() {
        return nomination;
    }
}
