package com.example.Awardify.Model;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class ActorInfo implements Serializable {
    @SerializedName("id")
    private int id;
    @SerializedName("enName")
    private String engName;
    @SerializedName("photo")
    private String photo;
    @SerializedName("name")
    private String name;
    @SerializedName("age")
    private int age;

    @Override
    public String toString() {
        return "ActorInfo{" +
                "id=" + id +
                ", engName='" + engName + '\'' +
                ", photo='" + photo + '\'' +
                ", name='" + name + '\'' +
                ", age=" + age +
                '}';
    }

    public String getEngName() {
        return engName;
    }

    public ActorInfo(int id, String photo, String name, int age,String engName) {
        this.id = id;
        this.engName = engName;
        this.photo = photo;
        this.name = name;
        this.age = age;
    }

    public int getId() {
        return id;
    }

    public String getPhoto() {
        return photo;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}
