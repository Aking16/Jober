package com.example.jober;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;

import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import com.google.android.material.snackbar.Snackbar;

public class loginFragement extends Fragment {
    EditText user, pass;
    ConstraintLayout layout;
    Button btn;
    TextView forgetpass, header;
    float v = 0;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        ViewGroup root = (ViewGroup) inflater.inflate(R.layout.login_fragement, container, false);

        SharedPreferences db = getActivity().getSharedPreferences("user_db", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = db.edit();

        btn = root.findViewById(R.id.lgn_button);
        forgetpass = root.findViewById(R.id.forgetpass);
        header = root.findViewById(R.id.lgn_header);
        user = root.findViewById(R.id.lgn_user);
        pass = root.findViewById(R.id.lgn_pass);
        layout = root.findViewById(R.id.lgnlayout);

        btn.setOnClickListener(view -> {
            String Username = user.getText().toString().trim();
            String Password = pass.getText().toString().trim();

            if (Username.isEmpty() && Password.isEmpty()) {
                snackbarHandle("نام کاربری خالی است!", R.drawable.baseline_close_24);

            } else {
                if (Password.equals(db.getString(Username, "No Data"))) {
                    snackbarHandle("با موفقیت انجام شد!", R.drawable.baseline_check_24);

                    new Handler().postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            Intent intent = new Intent(getActivity(), MainActivity.class);
                            intent.putExtra("username", Username);
                            startActivity(intent);
                            getActivity().finish();
                        }
                    }, 1000);
                } else {
                    snackbarHandle("اطلاعات اشتباه وارد شده!", R.drawable.baseline_close_24);
                }
            }
        });

        btn.setTranslationX(300);
        forgetpass.setTranslationX(300);
        header.setTranslationX(300);
        user.setTranslationX(300);
        pass.setTranslationX(300);

        btn.setAlpha(v);
        forgetpass.setAlpha(v);
        header.setAlpha(v);
        user.setAlpha(v);
        pass.setAlpha(v);

        btn.animate().translationX(0).alpha(1).setDuration(800).setStartDelay(300).start();
        forgetpass.animate().translationX(0).alpha(1).setDuration(800).setStartDelay(500).start();
        header.animate().translationX(0).alpha(1).setDuration(800).setStartDelay(500).start();
        user.animate().translationX(0).alpha(1).setDuration(800).setStartDelay(500).start();
        pass.animate().translationX(0).alpha(1).setDuration(800).setStartDelay(700).start();

        return root;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
    }

    private void snackbarHandle(String message, int icon) {
        Snackbar snk = Snackbar.make(layout, message, Snackbar.LENGTH_LONG);
        View snkLayout = snk.getView();
        TextView snkTXT = (TextView) snkLayout.findViewById(com.google.android.material.R.id.snackbar_text);

        snkLayout.setBackgroundResource(R.color.white);
        snkTXT.setCompoundDrawablesWithIntrinsicBounds(icon, 0, 0, 0);
        snkTXT.setTextColor(Color.BLACK);
        snkTXT.setTextAlignment(View.TEXT_ALIGNMENT_VIEW_END);
        snk.show();
    }
}



