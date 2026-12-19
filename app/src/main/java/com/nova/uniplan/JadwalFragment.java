package com.nova.uniplan;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;

/**
 * Menu 2 - Jadwal kuliah. Semua pengguna bisa melihat jadwal,
 * tetapi tombol "Tambah Jadwal" hanya muncul untuk Admin.
 */
public class JadwalFragment extends Fragment {

    private static final String ARG_STATUS = "status";

    // hari, mata kuliah, keterangan
    private static final String[][] DATA_JADWAL = {
            {"SEN", "Pemrograman Bergerak", "Kelas IF702  |  19.30 - 21.10 WIB"},
            {"SEL", "Metodologi Penelitian TI", "Kelas IF702  |  19.30 - 21.10 WIB"},
            {"RAB", "Kriptografi dan Steganografi", "Kelas IF602  |  20.00 - 21.40 WIB"},
            {"KAM", "PPPTIK", "Kelas IF602  |  19.30 - 21.10 WIB"},
            {"SAB", "Diskusi Kelompok", "Zoom  |  10.00 - 11.30 WIB"}
    };

    public JadwalFragment() {
        super(R.layout.fragment_jadwal);
    }

    public static JadwalFragment newInstance(String status) {
        JadwalFragment fragment = new JadwalFragment();
        Bundle args = new Bundle();
        args.putString(ARG_STATUS, status);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        String status = getArguments() != null ? getArguments().getString(ARG_STATUS, "User") : "User";
        boolean isAdmin = "Admin".equalsIgnoreCase(status);

        LinearLayout daftar = view.findViewById(R.id.listJadwal);
        LayoutInflater inflater = LayoutInflater.from(requireContext());

        for (String[] j : DATA_JADWAL) {
            View item = inflater.inflate(R.layout.item_jadwal, daftar, false);
            ((TextView) item.findViewById(R.id.tvHari)).setText(j[0]);
            ((TextView) item.findViewById(R.id.tvMatkul)).setText(j[1]);
            ((TextView) item.findViewById(R.id.tvDetail)).setText(j[2]);
            daftar.addView(item);
        }

        View btnTambah = view.findViewById(R.id.btnTambahJadwal);
        btnTambah.setVisibility(isAdmin ? View.VISIBLE : View.GONE);
        final LinearLayout daftarFinal = daftar;
        final LayoutInflater inflaterFinal = inflater;
        btnTambah.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                final EditText input = new EditText(requireContext());
                input.setHint("Nama mata kuliah / kegiatan");
                input.setSingleLine(true);
                new AlertDialog.Builder(requireContext())
                        .setTitle("Tambah Jadwal")
                        .setView(input)
                        .setPositiveButton("Simpan", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                String nama = input.getText().toString().trim();
                                if (nama.isEmpty()) {
                                    Toast.makeText(requireContext(), "Nama tidak boleh kosong", Toast.LENGTH_SHORT).show();
                                    return;
                                }
                                View item = inflaterFinal.inflate(R.layout.item_jadwal, daftarFinal, false);
                                ((TextView) item.findViewById(R.id.tvHari)).setText("BARU");
                                ((TextView) item.findViewById(R.id.tvMatkul)).setText(nama);
                                ((TextView) item.findViewById(R.id.tvDetail)).setText("Ditambahkan oleh Admin");
                                daftarFinal.addView(item);
                            }
                        })
                        .setNegativeButton("Batal", null)
                        .show();
            }
        });
    }
}
