package com.ridecompare;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.ridecompare.utils.PrefsManager;

public class RegisterActivity extends AppCompatActivity {

    private EditText etName, etEmail, etPhone, etDob, etAddress, etPassword;
    private Button btnRegister;
    private TextView tvLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        etName = findViewById(R.id.etRegName);
        etEmail = findViewById(R.id.etRegEmail);
        etPhone = findViewById(R.id.etRegPhone);
        etDob = findViewById(R.id.etRegDob);
        etAddress = findViewById(R.id.etRegAddress);
        etPassword = findViewById(R.id.etRegPassword);
        btnRegister = findViewById(R.id.btnRegister);
        tvLogin = findViewById(R.id.tvGoToLogin);

        btnRegister.setOnClickListener(v -> {
            if (validateInputs()) {
                // Mock registration
                PrefsManager.setLoggedIn(this, true);
                Toast.makeText(this, "Registration Successful!", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(this, MainActivity.class));
                finish();
            }
        });

        tvLogin.setOnClickListener(v -> finish());
    }

    private boolean validateInputs() {
        if (etName.getText().toString().isEmpty() ||
            etEmail.getText().toString().isEmpty() ||
            etPhone.getText().toString().isEmpty() ||
            etPassword.getText().toString().isEmpty()) {
            Toast.makeText(this, "Please fill required fields", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }
}
