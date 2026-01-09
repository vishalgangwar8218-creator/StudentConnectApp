package com.example.studentconnectapp;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class JobModel implements Serializable {
    @SerializedName("id")
    private int id;

    @SerializedName("title")
    private String title;

    @SerializedName("company")
    private String company;

    @SerializedName("location")
    private String location;

    @SerializedName("stipend")
    private String stipend;

    @SerializedName("description")
    private String description;

    @SerializedName("created_at")
    private String createdAt;

    public int getId(){
        return id;
    }
    public String getTitle(){
        return title;
    }
    public String getCompany(){
        return company;
    }
    public String getLocation(){
        return location;
    }
    public String getStipend(){
        return stipend;
    }
    public String getDescription(){
        return description;
    }
}
