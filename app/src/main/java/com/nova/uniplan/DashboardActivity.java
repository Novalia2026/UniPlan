package com.nova.uniplan;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

public class DashboardActivity extends AppCompatActivity {

    public static final String EXTRA_NAMA = "extra_nama";
    public static final String EXTRA_STATUS = "extra_status";

    private String nama;
    private String status;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // ambil data yang dikirim dari halaman Login
        nama = getIntent().getStringExtra(EXTRA_NAMA);
        status = getIntent().getStringExtra(EXTRA_STATUS);
        if (nama == null) nama = "Pengguna";
        if (status == null) status = "User";

        findViewById(R.id.btnLogout).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                konfirmasiLogout();
            }
        });

        BottomNavigationView bottomNav = findViewById(R.id.bottomNav);
        bottomNav.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int id = item.getItemId();
                Fragment fragment;
                if (id == R.id.menu_beranda) {
                    fragment = BerandaFragment.newInstance(nama, status);
                } else if (id == R.id.menu_jadwal) {
                    fragment = JadwalFragment.newInstance(status);
                } else {
                    fragment = ProfilFragment.newInstance(nama, status);
                }
                tampilkanFragment(fragment);
                return true;
            }
        });

        // saat pertama dibuka, langsung tampilkan menu Beranda
        if (savedInstanceState == null) {
            bottomNav.setSelectedItemId(R.id.menu_beranda);
        }
    }

    private void tampilkanFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .commit();
    }

    private void konfirmasiLogout() {
        new AlertDialog.Builder(this)
                .setTitle("Logout")
                .setMessage("Yakin ingin keluar dari akun " + nama + "?")
                .setPositiveButton("Ya, keluar", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        Intent intent = new Intent(DashboardActivity.this, LoginActivity.class);
                        // bersihkan tumpukan halaman supaya tombol back tidak kembali ke dashboard
                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        startActivity(intent);
                    }
                })
                .setNegativeButton("Batal", null)
                .show();
    }
}
