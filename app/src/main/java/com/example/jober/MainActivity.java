package com.example.jober;

import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.drawerlayout.widget.DrawerLayout;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.snackbar.Snackbar;

public class MainActivity extends AppCompatActivity {


    public DrawerLayout drawerLayout;
    public ActionBarDrawerToggle actionBarDrawerToggle;
    CoordinatorLayout layout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        drawerLayout = findViewById(R.id.layoutDrawer);
        actionBarDrawerToggle = new ActionBarDrawerToggle(this, drawerLayout, R.string.nav_open, R.string.nav_close);

        drawerLayout.addDrawerListener(actionBarDrawerToggle);
        actionBarDrawerToggle.syncState();

        //getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        Intent intentData = getIntent();
        String username = intentData.getStringExtra("username");

        layout = findViewById(R.id.layoutMain);
        FrameLayout userFrame = findViewById(R.id.userFrame);
        TextView txtUser = findViewById(R.id.main_user);
        CollapsingToolbarLayout collapsingToolbarLayout = findViewById(R.id.collapsingToolbarLayout);
        AppBarLayout appBarLayout = findViewById(R.id.appBarLayout);
        Button btnApply = findViewById(R.id.btnApply);
        Button btnApply2 = findViewById(R.id.btnApply2);
        Button btnApply3 = findViewById(R.id.btnApply3);

        txtUser.setText(username);

        btnApply.setOnClickListener(view -> {
            snackbarHandle("با موفقیت درخواست داده شد!", R.drawable.baseline_check_24);
        });

        btnApply2.setOnClickListener(view -> {
            snackbarHandle("با موفقیت درخواست داده شد!", R.drawable.baseline_check_24);
        });

        btnApply3.setOnClickListener(view -> {
            snackbarHandle("با موفقیت درخواست داده شد!", R.drawable.baseline_check_24);
        });

        userFrame.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, UserActivity.class);
            intent.putExtra("username", username);
            startActivity(intent);
        });

        appBarLayout.addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() {
            boolean isShow = true;
            int scrollRange = -1;

            @Override
            public void onOffsetChanged(AppBarLayout appBarLayout, int verticalOffset) {
                if (scrollRange == -1) {
                    scrollRange = appBarLayout.getTotalScrollRange();
                }
                if (scrollRange + verticalOffset == 0) {
                    collapsingToolbarLayout.setTitle("Jober");
                    isShow = true;
                } else if(isShow) {
                    collapsingToolbarLayout.setTitle(" ");//careful there should a space between double quote otherwise it wont work
                    isShow = false;
                }
            }
        });
    }

    private void snackbarHandle(String message, int icon) {
        Snackbar snk = Snackbar.make(layout, message, Snackbar.LENGTH_INDEFINITE);
        View snkLayout = snk.getView();
        TextView snkTXT = (TextView) snkLayout.findViewById(com.google.android.material.R.id.snackbar_text);

        snkLayout.setBackgroundResource(R.color.white);
        snkTXT.setCompoundDrawablesWithIntrinsicBounds(icon, 0, 0, 0);
        snkTXT.setTextColor(Color.BLACK);
        snkTXT.setTextAlignment(View.TEXT_ALIGNMENT_VIEW_END);
        snk.show();
    }
}