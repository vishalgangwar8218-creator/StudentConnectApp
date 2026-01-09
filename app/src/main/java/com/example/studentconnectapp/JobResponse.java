package com.example.studentconnectapp;

import java.util.List;

public class JobResponse {
    private boolean success;
    private List<JobModel> jobs;

    public boolean isSuccess(){
        return success;
    }
    public List<JobModel> getJobs(){
        return jobs;
    }
}
