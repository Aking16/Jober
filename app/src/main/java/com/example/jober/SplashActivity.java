package com.example.jober;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import android.os.Bundle;
import android.os.Handler;
import android.widget.ImageView;
import android.widget.TextView;

import com.airbnb.lottie.LottieAnimationView;

public class SplashActivity extends AppCompatActivity {

    private static final int NUM_Pages = 3;
    LottieAnimationView anim;
    ImageView splash_bg, splash_logo;
    TextView splash_txt;
    private ViewPager viewPager;
    private ScreenSlidePageAdapater pageAdapater;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        anim = findViewById(R.id.splash_anim);
        splash_bg = findViewById(R.id.splash_bg);
        splash_txt= findViewById(R.id.splash_text);
        splash_logo= findViewById(R.id.splash_logo);

        splash_bg.animate().translationY(-30000).setDuration(2000).setStartDelay(4000);
        anim.animate().translationY(20000).setDuration(2000).setStartDelay(4000);
        splash_txt.animate().translationY(20000).setDuration(2000).setStartDelay(4000);
        splash_logo.animate().translationY(20000).setDuration(2000).setStartDelay(4000);


        viewPager = findViewById(R.id.pager);
        pageAdapater = new ScreenSlidePageAdapater(getSupportFragmentManager());
        viewPager.setAdapter(pageAdapater);
    }

    private class ScreenSlidePageAdapater extends FragmentPagerAdapter {

        public ScreenSlidePageAdapater(@NonNull FragmentManager fm) {
            super(fm);
        }

        @NonNull
        @Override
        public Fragment getItem(int position) {

            switch (position) {
                case 0:
                    return new fragement_slider1();
                case 1:
                    return new fragement_slider2();
                case 2:
                    return new fragement_slider3();
            }
            return null;
        }

        @Override
        public int getCount() {
            return NUM_Pages;
        }
    }
}