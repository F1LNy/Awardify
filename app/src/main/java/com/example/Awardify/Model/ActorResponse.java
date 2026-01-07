package com.example.Awardify.Model;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ActorResponse {
    @SerializedName("docs")
    private List<ActorInfo> actor;

    public List<ActorInfo> getActor() {
        return actor;
    }

    @Override
    public String toString() {
        return "ActorResponse{" +
                "actor=" + actor +
                '}';
    }

    public ActorResponse(List<ActorInfo> actor) {
        this.actor = actor;
    }
}
