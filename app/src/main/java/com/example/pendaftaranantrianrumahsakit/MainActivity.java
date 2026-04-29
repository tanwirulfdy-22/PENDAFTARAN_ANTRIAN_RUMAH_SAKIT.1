package com.example.pendaftaranantrianrumahsakit;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etEmail, etPassword;
    Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_login);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnLogin.setOnClickListener(new View.OnClickListener()

        {
            @Override
            public void onClick(View v) {

                String email = etEmail.getText().toString().trim();
                String password = etPassword.getText().toString().trim();

                // Validasi input kosong
                if (email.isEmpty()) {

                    etEmail.setError("Email tidak boleh kosong");
                    etEmail.requestFocus();

                } else if (password.isEmpty()) {

                    etPassword.setError("Password tidak boleh kosong");
                    etPassword.requestFocus();

                } else {

                    if (email.equals("admin@gmail.com")
                            && password.equals("12345")) {

                        Toast.makeText(
                                MainActivity.this,
                                "Login Berhasil",
                                Toast.LENGTH_SHORT
                        ).show();

                    } else {

                        Toast.makeText(
                                MainActivity.this,
                                "Email atau Password Salah",
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                }
            }
        });
    }
}