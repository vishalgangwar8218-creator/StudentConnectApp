package com.example.studentconnectapp;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface ApiInterface {
    @POST("login.php")
    Call<LoginResponse> loginUser(@Body LoginRequest request);

    @POST("register.php")
    Call<CommonResponse> registerUser(@Body RegisterRequest request);

    @GET("get_jobs.php")
    Call<JobResponse> getJobs();

    @POST("apply_job.php")
    Call<CommonResponse> applyJob(@Body ApplyJobRequest request);

    @POST("get_applied_jobs.php")
    Call<JobResponse> getAppliedJobs(@Body UserRequest request);
}
