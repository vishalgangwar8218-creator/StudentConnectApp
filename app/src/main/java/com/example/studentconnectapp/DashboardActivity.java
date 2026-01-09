package com.example.studentconnectapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DashboardActivity extends AppCompatActivity {

    TextView tvWelcome,tvEmail;
    Button btnLogout,btnJobs,btnAppliedJobs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dashboard);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        tvWelcome=(TextView) findViewById(R.id.tvWelcome);
        tvEmail=(TextView) findViewById(R.id.tvEmail);
        btnLogout=(Button) findViewById(R.id.btnLogout);
        btnJobs=(Button) findViewById(R.id.btnJobs);
        btnAppliedJobs=(Button) findViewById(R.id.btnAppliedJobs);

        SharedPreferences sp=getSharedPreferences("USER_SESSION",MODE_PRIVATE);
        String name=sp.getString("name","User");
        String email=sp.getString("email","");


        tvWelcome.setText("Welcome, " + name);
        tvEmail.setText("Email: " + email);

        btnJobs.setOnClickListener(v -> {
            startActivity(new Intent(DashboardActivity.this, JobList.class));
        });

        btnAppliedJobs.setOnClickListener(v -> {
            startActivity(new Intent(DashboardActivity.this, AppliedJobsActivity.class));
        });

        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPreferences.Editor editor=sp.edit();
                editor.clear();
                editor.apply();

                startActivity(new Intent(DashboardActivity.this,LoginActivity.class));
                finish();
            }
        });
    }
}