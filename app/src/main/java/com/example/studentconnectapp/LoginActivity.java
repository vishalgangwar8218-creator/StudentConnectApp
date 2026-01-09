package com.example.studentconnectapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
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


public class LoginActivity extends AppCompatActivity {

    EditText etEmail,etPassword;
    Button btnLogin;
    TextView tvRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        etEmail=(EditText) findViewById(R.id.etEmail);
        etPassword=(EditText) findViewById(R.id.etPassword);
        btnLogin=(Button) findViewById(R.id.btnLogin);
        tvRegister=(TextView) findViewById(R.id.tvRegister);

        btnLogin.setOnClickListener(v -> loginUser());

        tvRegister.setOnClickListener(v -> startActivity(new Intent(this, RegisterActivity.class)));

        SharedPreferences sp=getSharedPreferences("USER_SESSION",MODE_PRIVATE);

        if (sp.getBoolean("isLogin",false)){
            startActivity(new Intent(LoginActivity.this,DashboardActivity.class));
            finish();
        }
    }
    private void loginUser(){
        LoginRequest request=new LoginRequest();
        request.email = etEmail.getText().toString();
        request.password = etPassword.getText().toString();

        ApiInterface api = RetrofitClient.getClient().create(ApiInterface.class);
        api.loginUser(request).enqueue(new Callback<LoginResponse>() {
            @Override
            public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    if (response.body().isSuccess()) {
                        SharedPreferences sp = getSharedPreferences("USER_SESSION", MODE_PRIVATE);
                        SharedPreferences.Editor editor = sp.edit();

                        editor.putBoolean("isLogin", true);
                        editor.putInt("id", response.body().getUser().getId());
                        editor.putString("name", response.body().getUser().getName());
                        editor.putString("email", response.body().getUser().getEmail());
                        editor.putString("role", response.body().getUser().getRole());

                        editor.apply();

                        Toast.makeText(LoginActivity.this, "Welcom" + response.body().user.name, Toast.LENGTH_SHORT).show();

                        Intent intent = new Intent(LoginActivity.this, DashboardActivity.class);
                        startActivity(intent);
                        finish();
                    } else {
                        Toast.makeText(LoginActivity.this, response.body().message, Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(LoginActivity.this, "Server error", Toast.LENGTH_SHORT).show();
                }
            }
            @Override
            public void onFailure(Call<LoginResponse> call, Throwable t) {
                Toast.makeText(LoginActivity.this, t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}