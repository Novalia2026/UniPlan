package com.nova.uniplan;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    /**
     * Daftar akun yang boleh login. Urutan: username, password, status, nama yang ditampilkan.
     * Nilai ini yang dipakai penguji untuk mencoba aplikasi.
     */
    private static final String[][] DAFTAR_AKUN = {
            {"nova", "nova123", "Admin", "Nova"},
            {"mahasiswa", "mhs123", "User", "Mahasiswa Siber"}
    };

    private EditText etUsername, etPassword;
    private Spinner spStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        spStatus = findViewById(R.id.spStatus);

        UiHelper.aturTogglePassword(etPassword, (ImageView) findViewById(R.id.ivTogglePassword));
        UiHelper.aturSpinnerStatus(this, spStatus, findViewById(R.id.rowStatus));

        findViewById(R.id.btnLogin).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prosesLogin();
            }
        });

        findViewById(R.id.btnReset).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                etUsername.setText("");
                etPassword.setText("");
                spStatus.setSelection(0);
                etUsername.requestFocus();
            }
        });

        // link menuju halaman Register
        findViewById(R.id.tvKeRegister).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(LoginActivity.this, RegisterActivity.class));
                finish();
            }
        });
    }

    private void prosesLogin() {
        String username = etUsername.getText().toString().trim();
        String password = etPassword.getText().toString();
        int posisiStatus = spStatus.getSelectedItemPosition();

        // 1. validasi isian kosong
        if (username.isEmpty()) {
            etUsername.setError("Username tidak boleh kosong");
            etUsername.requestFocus();
            return;
        }
        if (password.isEmpty()) {
            etPassword.setError("Password tidak boleh kosong");
            etPassword.requestFocus();
            return;
        }
        if (posisiStatus == 0) {
            Toast.makeText(this, "Silakan pilih status terlebih dahulu", Toast.LENGTH_SHORT).show();
            return;
        }

        String status = UiHelper.PILIHAN_STATUS[posisiStatus];

        // 2. cocokkan dengan daftar akun
        for (String[] akun : DAFTAR_AKUN) {
            boolean cocok = akun[0].equalsIgnoreCase(username)
                    && akun[1].equals(password)
                    && akun[2].equals(status);
            if (cocok) {
                Toast.makeText(this, "Login berhasil", Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(this, DashboardActivity.class);
                intent.putExtra(DashboardActivity.EXTRA_NAMA, akun[3]);
                intent.putExtra(DashboardActivity.EXTRA_STATUS, akun[2]);
                startActivity(intent);
                finish();
                return;
            }
        }

        Toast.makeText(this, "Username, password, atau status salah", Toast.LENGTH_LONG).show();
    }
}
