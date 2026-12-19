package com.nova.uniplan;

import android.content.Context;
import android.graphics.Color;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

/**
 * Fungsi bantu yang dipakai bersama oleh halaman Login dan Register,
 * supaya kode tidak ditulis dua kali.
 */
public class UiHelper {

    public static final String[] PILIHAN_STATUS = {"Pilih status", "Admin", "User"};

    /** Ikon mata: klik untuk menampilkan / menyembunyikan password. */
    public static void aturTogglePassword(final EditText etPassword, final ImageView ivToggle) {
        final boolean[] tampil = {false};
        ivToggle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tampil[0] = !tampil[0];
                if (tampil[0]) {
                    etPassword.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                    ivToggle.setImageResource(R.drawable.ic_visibility_off);
                } else {
                    etPassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    ivToggle.setImageResource(R.drawable.ic_visibility);
                }
                etPassword.setSelection(etPassword.getText().length()); // kursor tetap di akhir teks
            }
        });
    }

    /** Mengisi Spinner status (Admin / User). Item pertama hanya petunjuk, tidak bisa dipilih. */
    public static void aturSpinnerStatus(Context context, final Spinner spinner, View barisSpinner) {
        final int warnaTeks = ContextCompat.getColor(context, R.color.text_primary);

        ArrayAdapter<String> adapter = new ArrayAdapter<String>(context, R.layout.item_spinner, PILIHAN_STATUS) {
            @Override
            public boolean isEnabled(int position) {
                return position != 0;
            }

            @Override
            public View getView(int position, View convertView, ViewGroup parent) {
                TextView tv = (TextView) super.getView(position, convertView, parent);
                tv.setTextColor(position == 0 ? Color.parseColor("#A9A3C2") : warnaTeks);
                tv.setPadding(0, 0, 0, 0);
                return tv;
            }

            @Override
            public View getDropDownView(int position, View convertView, ViewGroup parent) {
                TextView tv = (TextView) super.getDropDownView(position, convertView, parent);
                tv.setTextColor(position == 0 ? Color.parseColor("#A9A3C2") : warnaTeks);
                return tv;
            }
        };
        adapter.setDropDownViewResource(R.layout.item_spinner);
        spinner.setAdapter(adapter);

        // klik di mana saja pada baris (termasuk ikon panah) ikut membuka spinner
        barisSpinner.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                spinner.performClick();
            }
        });
    }
}
