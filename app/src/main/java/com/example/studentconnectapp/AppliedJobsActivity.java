package com.example.studentconnectapp;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AppliedJobsActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    JobAdapter adapter;
    List<JobModel> list=new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_applied_jobs);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        recyclerView=findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter=new JobAdapter(list,AppliedJobsActivity.this);
        recyclerView.setAdapter(adapter);

        loadAppliedJobs();
    }

    private void loadAppliedJobs(){
        SharedPreferences sp=getSharedPreferences("USER_SESSION",MODE_PRIVATE);
        int userId=sp.getInt("id",0);

        ApiInterface api=RetrofitClient.getClient().create(ApiInterface.class);
        api.getAppliedJobs(new UserRequest(userId)).enqueue(new Callback<JobResponse>() {
            @Override
            public void onResponse(Call<JobResponse> call, Response<JobResponse> response) {
                if (response.body()!=null && response.body().isSuccess()){
                    list.clear();
                    list.addAll(response.body().getJobs());
                    adapter.notifyDataSetChanged();
                }
            }

            @Override
            public void onFailure(Call<JobResponse> call, Throwable t) {
                Toast.makeText(AppliedJobsActivity.this, "Error", Toast.LENGTH_SHORT).show();
            }
        });
    }
}