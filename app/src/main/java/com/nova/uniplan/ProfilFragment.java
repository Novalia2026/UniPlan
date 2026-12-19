package com.nova.uniplan;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

/** Menu 3 - Profil pengguna yang sedang login. */
public class ProfilFragment extends Fragment {

    private static final String ARG_NAMA = "nama";
    private static final String ARG_STATUS = "status";

    public ProfilFragment() {
        super(R.layout.fragment_profil);
    }

    public static ProfilFragment newInstance(String nama, String status) {
        ProfilFragment fragment = new ProfilFragment();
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

        ((TextView) view.findViewById(R.id.tvNamaProfil)).setText(nama);

        TextView badge = view.findViewById(R.id.tvBadgeProfil);
        badge.setText(status);
        badge.setBackgroundResource(isAdmin ? R.drawable.bg_badge_admin : R.drawable.bg_badge_user);

        ((TextView) view.findViewById(R.id.tvInfo1)).setText("Status akun  :  " + status);
        ((TextView) view.findViewById(R.id.tvInfo2)).setText("Program studi  :  PJJ Informatika");
        ((TextView) view.findViewById(R.id.tvInfo3)).setText("Hak akses  :  " + (isAdmin ? "Semua fitur" : "Sebagian fitur"));
    }
}
