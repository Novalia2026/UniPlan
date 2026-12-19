package com.nova.uniplan;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetDialog;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

/**
 * Menu 1 - Beranda. Menampilkan nama + status pengguna dan kumpulan fitur.
 * Admin melihat semua fitur, User hanya fitur yang tidak ditandai "khusus Admin".
 */
public class BerandaFragment extends Fragment {

    private static final String ARG_NAMA = "nama";
    private static final String ARG_STATUS = "status";

    /** Satu data fitur: nama, ikon, hak akses, deskripsi, dan contoh isi yang ditampilkan. */
    private static class Fitur {
        final String nama;
        final int ikon;
        final boolean khususAdmin;
        final String deskripsi;
        final String[] isi;

        Fitur(String nama, int ikon, boolean khususAdmin, String deskripsi, String[] isi) {
            this.nama = nama;
            this.ikon = ikon;
            this.khususAdmin = khususAdmin;
            this.deskripsi = deskripsi;
            this.isi = isi;
        }
    }

    private static final Fitur[] DAFTAR_FITUR = {
            new Fitur("Kelola Pengguna", R.drawable.ic_group, true,
                    "Mengatur akun mahasiswa yang terdaftar di UniPlan.",
                    new String[]{"nova  -  Admin", "mahasiswa  -  User", "Total akun aktif: 2"}),
            new Fitur("Data Master", R.drawable.ic_storage, true,
                    "Data induk yang dipakai di seluruh aplikasi.",
                    new String[]{"Mata kuliah: 5", "Program studi: PJJ Informatika", "Semester: Ganjil 2026/2027"}),
            new Fitur("Laporan", R.drawable.ic_chart, true,
                    "Ringkasan kegiatan kuliah selama semester berjalan.",
                    new String[]{"Kehadiran sesi daring: 92%", "Tugas selesai: 8 dari 10", "UTS terjadwal: 3 mata kuliah"}),
            new Fitur("Pengaturan", R.drawable.ic_settings, true,
                    "Pengaturan umum aplikasi.",
                    new String[]{"Bahasa: Indonesia", "Tema: Claymorphism", "Versi aplikasi: 1.0"}),
            new Fitur("Pengumuman", R.drawable.ic_speaker, false,
                    "Informasi terbaru seputar perkuliahan.",
                    new String[]{"UTS berlangsung 7 - 20 Desember 2026", "Kumpulkan lembar jawaban dalam format PDF", "Pastikan tautan jawaban sudah dibuka aksesnya"}),
            new Fitur("Notifikasi", R.drawable.ic_bell, false,
                    "Pengingat yang perlu Anda perhatikan.",
                    new String[]{"Jadwal kelas Pemrograman Bergerak besok malam", "Ada 2 tugas yang mendekati batas waktu"}),
            new Fitur("Bantuan", R.drawable.ic_help, false,
                    "Panduan singkat memakai UniPlan.",
                    new String[]{"Menu Beranda: lihat fitur sesuai hak akses", "Menu Jadwal: lihat jadwal kuliah", "Menu Profil: lihat data akun Anda"})
    };

    public BerandaFragment() {
        super(R.layout.fragment_beranda);
    }

    public static BerandaFragment newInstance(String nama, String status) {
        BerandaFragment fragment = new BerandaFragment();
        Bundle args = new Bundle();
        args.putString(ARG_NAMA, nama);
        args.putString(ARG_STATUS, status);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        String nama = getArguments() != null ? getArguments().getString(ARG_NAMA, "Pengguna") : "Pengguna";
        String status = getArguments() != null ? getArguments().getString(ARG_STATUS, "User") : "User";
        boolean isAdmin = "Admin".equalsIgnoreCase(status);

        ((TextView) view.findViewById(R.id.tvNama)).setText(nama);

        TextView tvBadge = view.findViewById(R.id.tvBadge);
        tvBadge.setText(isAdmin ? "Admin - Akses Penuh" : "User - Akses Terbatas");
        tvBadge.setBackgroundResource(isAdmin ? R.drawable.bg_badge_admin : R.drawable.bg_badge_user);

        TextView tvInfo = view.findViewById(R.id.tvInfoAkses);
        tvInfo.setText(isAdmin
                ? "Sebagai Admin, Anda dapat mengakses semua fitur yang tersedia pada aplikasi ini."
                : "Sebagai User, Anda hanya dapat mengakses beberapa fitur yang tersedia.");

        view.findViewById(R.id.cardCatatan).setVisibility(isAdmin ? View.GONE : View.VISIBLE);

        isiGridFitur((GridLayout) view.findViewById(R.id.gridFitur), isAdmin);
    }

    private void isiGridFitur(GridLayout grid, boolean isAdmin) {
        LayoutInflater inflater = LayoutInflater.from(requireContext());
        int jarak = (int) (5 * getResources().getDisplayMetrics().density);

        for (final Fitur fitur : DAFTAR_FITUR) {
            if (fitur.khususAdmin && !isAdmin) {
                continue; // User tidak melihat fitur khusus Admin
            }

            View item = inflater.inflate(R.layout.item_fitur, grid, false);
            ((ImageView) item.findViewById(R.id.ivIkon)).setImageResource(fitur.ikon);
            ((TextView) item.findViewById(R.id.tvNamaFitur)).setText(fitur.nama);

            // lebar tiap kotak dibagi rata (3 kolom)
            GridLayout.LayoutParams lp = new GridLayout.LayoutParams(
                    GridLayout.spec(GridLayout.UNDEFINED, 1f),
                    GridLayout.spec(GridLayout.UNDEFINED, 1f));
            lp.width = 0;
            lp.setMargins(jarak, jarak, jarak, jarak);
            item.setLayoutParams(lp);

            item.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    tampilkanDetail(fitur);
                }
            });
            grid.addView(item);
        }
    }

    /** Membuka panel dari bawah layar yang berisi isi fitur yang dipilih. */
    private void tampilkanDetail(Fitur fitur) {
        BottomSheetDialog dialog = new BottomSheetDialog(requireContext());
        View v = LayoutInflater.from(requireContext()).inflate(R.layout.dialog_fitur, null);

        ((ImageView) v.findViewById(R.id.ivIkonDialog)).setImageResource(fitur.ikon);
        ((TextView) v.findViewById(R.id.tvJudulDialog)).setText(fitur.nama);
        ((TextView) v.findViewById(R.id.tvDeskripsiDialog)).setText(fitur.deskripsi);

        android.widget.LinearLayout daftar = v.findViewById(R.id.listIsiDialog);
        for (String baris : fitur.isi) {
            TextView tv = new TextView(requireContext());
            tv.setText("\u2022  " + baris);
            tv.setTextColor(getResources().getColor(R.color.text_primary));
            tv.setTextSize(14);
            tv.setPadding(0, 6, 0, 6);
            daftar.addView(tv);
        }

        final BottomSheetDialog d = dialog;
        v.findViewById(R.id.btnTutupDialog).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                d.dismiss();
            }
        });
        dialog.setContentView(v);
        dialog.show();
    }
}
