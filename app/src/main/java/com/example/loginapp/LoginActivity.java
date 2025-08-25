package com.example.loginapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    EditText etUsername, etPassword;
    Button btnLogin;
    CheckBox rememberCheck;
    DatabaseHelper db;

    SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        rememberCheck = findViewById(R.id.rememberCheck);
        btnLogin = findViewById(R.id.btnLogin);
        db = new DatabaseHelper(this);
        prefs = getSharedPreferences("loginPrefs", MODE_PRIVATE);

        String savedUser = prefs.getString("username", null);
        if (savedUser != null) {
            startActivity(new Intent(this, HomeActivity.class));
            finish();
        }

        btnLogin.setOnClickListener(v -> {
            String user = etUsername.getText().toString();
            String pass = etPassword.getText().toString();

            if (db.checkLogin(user, pass)) {
                if (rememberCheck.isChecked()) {
                    prefs.edit().putString("username", user).apply();
                }
                Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(this, HomeActivity.class));
                finish();
            } else {
                Toast.makeText(this, "Invalid Login", Toast.LENGTH_SHORT).show();
            }
        });
    }
}