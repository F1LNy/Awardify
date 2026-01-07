package com.example.Awardify.Model;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.List;

public class AwardResponse implements Serializable {
    @SerializedName("docs")
    private List<AwardDoc> award;

    public List<AwardDoc> getAward() {
        return award;
    }

}
