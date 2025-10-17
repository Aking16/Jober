package com.example.jober;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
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

public class signupFragement extends Fragment {

    EditText user, pass, confpass;
    ConstraintLayout layout;
    Button sgn_btn;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        ViewGroup root = (ViewGroup) inflater.inflate(R.layout.signup_fragement, container, false);

        SharedPreferences db = getActivity().getSharedPreferences("user_db", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = db.edit();

        sgn_btn = root.findViewById(R.id.sgn_button);
        user = root.findViewById(R.id.sgn_user);
        pass = root.findViewById(R.id.sgn_pass);
        confpass = root.findViewById(R.id.sgn_confpass);
        layout = root.findViewById(R.id.sgnLayout);

        sgn_btn.setOnClickListener(view -> {
            String Username = user.getText().toString().trim();
            String Passowrd = pass.getText().toString().trim();
            int PassowrdLength = pass.getText().length();
            String ConfPass = confpass.getText().toString().trim();

            if (Username.isEmpty() && Passowrd.isEmpty()) {
                snackbarHandle("نام کاربری خالی است!", R.drawable.baseline_close_24);
            } else if (PassowrdLength >= 6) {
                if (Passowrd.equals(ConfPass)) {
                    editor.putString(Username, Passowrd);
                    editor.apply();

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
                    snackbarHandle("رمزها با هم براری نمیکنند!", R.drawable.baseline_close_24);
                }
            } else {
                snackbarHandle("رمز باید 6 حروف باشد!", R.drawable.baseline_error_outline_24);
            }
        });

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
