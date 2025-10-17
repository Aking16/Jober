package com.example.jober;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;

public class UserActivity extends AppCompatActivity {

    SeekBar skbUI, skbFront, skbBack;
    TextView txtUI, txtFront, txtBack;
    FloatingActionButton fabSubmit;
    Snackbar snk;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user);

        Intent intentData = getIntent();
        String username = intentData.getStringExtra("username");

        ConstraintLayout layout = findViewById(R.id.layoutUser);
        skbUI = findViewById(R.id.skbUI);
        txtUI = findViewById(R.id.txtUI);
        skbFront = findViewById(R.id.skbFront);
        txtFront = findViewById(R.id.txtFront);
        skbBack = findViewById(R.id.skbBack);
        txtBack = findViewById(R.id.txtBack);
        TextView txtUser = findViewById(R.id.txtUserProf);
        TextView txtUserTag = findViewById(R.id.txtUserProfTag);
        fabSubmit = findViewById(R.id.fabSubmit);

        txtUser.setText("پروفایل " + username);
        txtUserTag.setText("@" + username);

        snk = Snackbar.make(layout, "با موفقیت ثبت شد!", Snackbar.LENGTH_SHORT);
        View snkLayout = snk.getView();
        TextView snkTXT = (TextView) snkLayout.findViewById(com.google.android.material.R.id.snackbar_text);

        snkLayout.setBackgroundResource(R.color.white);
        snkTXT.setCompoundDrawablesWithIntrinsicBounds(R.drawable.baseline_check_24, 0, 0, 0);
        snkTXT.setTextColor(Color.BLACK);
        snkTXT.setTextAlignment(View.TEXT_ALIGNMENT_VIEW_END);

        fabSubmit.setOnClickListener(view -> {
            snk.show();
        });

        skbUI.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {

            public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
                skillScale(i, txtUI);
            }

            public void onStartTrackingTouch(SeekBar seekBar) {
                // TODO Auto-generated method stub
            }

            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });

        skbFront.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
                skillScale(i, txtFront);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });

        skbBack.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
                skillScale(i, txtBack);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });
    }

    private void skillScale(int progressChangedValue, TextView txtTalent) {
        if (progressChangedValue <= 25) {
            txtTalent.setText("مبتدی");
        } else if (progressChangedValue <= 50) {
            txtTalent.setText("متوسط");
        } else if (progressChangedValue <= 75) {
            txtTalent.setText("حرفه ای");
        }
    }
}