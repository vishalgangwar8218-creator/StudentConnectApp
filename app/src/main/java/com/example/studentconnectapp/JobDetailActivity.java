package com.example.studentconnectapp;

import android.content.SharedPreferences;
import android.icu.text.CaseMap;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class JobDetailActivity extends AppCompatActivity {

    TextView tvTitle,tvCompany,tvLocation,tvStipend,tvDescription;
    Button btnApply;
    int jobId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_job_detail);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvTitle = findViewById(R.id.tvTitle);
        tvCompany = findViewById(R.id.tvCompany);
        tvLocation = findViewById(R.id.tvLocation);
        tvStipend = findViewById(R.id.tvStipend);
        tvDescription = findViewById(R.id.tvDescription);
        btnApply = findViewById(R.id.btnApply);

        jobId = getIntent().getIntExtra("job_id", 0);

        btnApply.setOnClickListener(v -> applyJob());

        JobModel job = (JobModel) getIntent().getSerializableExtra("job");

        if (job != null) {
            tvTitle.setText(job.getTitle());
            tvCompany.setText(job.getCompany());
            tvLocation.setText(job.getLocation());
            tvStipend.setText(job.getStipend());
            tvDescription.setText(job.getDescription());
        }
    }
    private void applyJob(){
            SharedPreferences sp = getSharedPreferences("USER_SESSION", MODE_PRIVATE);
            int userId = sp.getInt("id", 0);

            ApplyJobRequest request = new ApplyJobRequest();
            request.user_id = userId;
            request.job_id = jobId;

            ApiInterface api = RetrofitClient.getClient().create(ApiInterface.class);

            api.applyJob(request).enqueue(new Callback<CommonResponse>() {
                @Override
                public void onResponse(Call<CommonResponse> call, Response<CommonResponse> response) {
                    if (response.body() != null) {
                        Toast.makeText(JobDetailActivity.this, response.body().getMessage(), Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<CommonResponse> call, Throwable t) {
                    Toast.makeText(JobDetailActivity.this, "Error", Toast.LENGTH_SHORT).show();
                }
            });
    }
}