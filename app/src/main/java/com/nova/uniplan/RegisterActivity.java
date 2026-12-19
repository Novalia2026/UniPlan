package com.nova.uniplan;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Halaman Register. Sesuai soal, tombol Register sengaja tidak memiliki aksi apa pun.
 * Yang berfungsi hanya: tombol Reset, ikon mata pada password, spinner status,
 * dan link untuk kembali ke halaman Login.
 */
public class RegisterActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        final EditText etUsername = findViewById(R.id.etUsername);
        final EditText etPassword = findViewById(R.id.etPassword);
        final Spinner spStatus = findViewById(R.id.spStatus);

        UiHelper.aturTogglePassword(etPassword, (ImageView) findViewById(R.id.ivTogglePassword));
        UiHelper.aturSpinnerStatus(this, spStatus, findViewById(R.id.rowStatus));

        // btnRegister tidak diberi OnClickListener -> klik tidak melakukan apa-apa

        findViewById(R.id.btnReset).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                etUsername.setText("");
                etPassword.setText("");
                spStatus.setSelection(0);
                etUsername.requestFocus();
            }
        });

        findViewById(R.id.tvKeLogin).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(RegisterActivity.this, LoginActivity.class));
                finish();
            }
        });
    }
}
