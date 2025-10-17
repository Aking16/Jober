package com.example.jober;

import android.content.Context;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

public class LoginAdapter extends FragmentPagerAdapter {

    private Context context;
    int TotalTabs;

    public LoginAdapter(FragmentManager fm, Context context, int TotalTabs){
        super(fm);
        this.context = context;
        this.TotalTabs = TotalTabs;
    }

    @Override
    public int getCount() {
        return TotalTabs;
    }

    public Fragment getItem(int position){
        switch (position){
            case 0:
                loginFragement loginFragement = new loginFragement();
                return loginFragement;
            case 1:
                signupFragement signupFragement= new signupFragement();
                return signupFragement;
            default:
                return null;

        }
    }
}
