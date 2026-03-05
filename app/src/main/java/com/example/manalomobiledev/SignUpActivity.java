package com.example.manalomobiledev;

import android.content.Intent;
import android.os.Bundle;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SignUpActivity extends AppCompatActivity {

    public static final String EXTRA_MESSAGE = "com.example.manalomobiledev.MESSAGE";

    private boolean pwVisible        = false;
    private boolean confirmPwVisible = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        EditText etFirstName       = findViewById(R.id.etFirstName);
        EditText etLastName        = findViewById(R.id.etLastName);
        EditText etUsername        = findViewById(R.id.etUsername);
        EditText etPassword        = findViewById(R.id.etPassword);
        EditText etConfirmPassword = findViewById(R.id.etConfirmPassword);

        ImageButton btnTogglePw        = findViewById(R.id.btnTogglePw);
        ImageButton btnToggleConfirmPw = findViewById(R.id.btnToggleConfirmPw);
        TextView    tvSignIn           = findViewById(R.id.tvSignIn);
        Button      btnCreateAccount   = findViewById(R.id.btnCreateAccount);

        setFocusBackground(etFirstName);
        setFocusBackground(etLastName);
        setFocusBackground(etUsername);
        setFocusBackground(etPassword);
        setFocusBackground(etConfirmPassword);

        btnTogglePw.setOnClickListener(v -> {
            pwVisible = !pwVisible;
            etPassword.setTransformationMethod(pwVisible
                    ? HideReturnsTransformationMethod.getInstance()
                    : PasswordTransformationMethod.getInstance());
            btnTogglePw.setImageResource(pwVisible
                    ? R.drawable.ic_eye_off
                    : R.drawable.ic_eye);
            etPassword.setSelection(etPassword.getText().length());
        });

        btnToggleConfirmPw.setOnClickListener(v -> {
            confirmPwVisible = !confirmPwVisible;
            etConfirmPassword.setTransformationMethod(confirmPwVisible
                    ? HideReturnsTransformationMethod.getInstance()
                    : PasswordTransformationMethod.getInstance());
            btnToggleConfirmPw.setImageResource(confirmPwVisible
                    ? R.drawable.ic_eye_off
                    : R.drawable.ic_eye);
            etConfirmPassword.setSelection(etConfirmPassword.getText().length());
        });

        tvSignIn.setOnClickListener(v -> finish());

        btnCreateAccount.setOnClickListener(v -> {
            String firstName = etFirstName.getText().toString().trim();
            String lastName  = etLastName.getText().toString().trim();
            String username  = etUsername.getText().toString().trim();
            String password  = etPassword.getText().toString();
            String confirm   = etConfirmPassword.getText().toString();

            if (firstName.isEmpty()) { etFirstName.setError("Required"); return; }
            if (lastName.isEmpty())  { etLastName.setError("Required");  return; }
            if (username.isEmpty())  { etUsername.setError("Required");  return; }
            if (password.length() < 8) { etPassword.setError("Min. 8 characters"); return; }
            if (!password.equals(confirm)) { etConfirmPassword.setError("Passwords do not match"); return; }

            Intent intent = new Intent(this, WelcomeActivity.class);
            intent.putExtra(EXTRA_MESSAGE, firstName);
            startActivity(intent);
            finish();
        });
    }

    private void setFocusBackground(EditText et) {
        et.setOnFocusChangeListener((view, hasFocus) ->
            view.setBackgroundResource(hasFocus
                    ? R.drawable.bg_input_focused
                    : R.drawable.bg_input));
    }
}
