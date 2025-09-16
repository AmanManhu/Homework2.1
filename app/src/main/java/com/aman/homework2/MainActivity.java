package com.aman.homework2;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class MainActivity extends AppCompatActivity {
    TextView tv_enter;
    TextView tv_welcome;
    TextView tv_definition;
    TextView tv_forgot_password;
    TextView tv_tap_here;
    MaterialButton btn_enter;
    TextInputEditText et_email;
    TextInputEditText et_password;
    TextInputLayout til_email;
    TextInputLayout til_password;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        tv_enter = findViewById(R.id.tv_enter);
        tv_welcome = findViewById(R.id.tv_welcome);
        tv_definition = findViewById(R.id.tv_definition);
        tv_forgot_password = findViewById(R.id.tv_forgot_password);
        tv_tap_here = findViewById(R.id.tv_tap_here);
        btn_enter = findViewById(R.id.btn_enter);
        et_email = findViewById(R.id.et_gmail);
        et_password = findViewById(R.id.password_et);
        til_email = findViewById(R.id.til_gmail);
        til_password = findViewById(R.id.til_password);
        btn_enter.setEnabled(false);
        btn_enter.setBackgroundColor(ContextCompat.getColor(this, R.color.serui));

        TextWatcher textWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                boolean enable = !et_email.getText().toString().isEmpty() &&
                        !et_password.getText().toString().isEmpty();
                btn_enter.setEnabled(enable);
                btn_enter.setBackgroundColor(ContextCompat.getColor(
                        MainActivity.this, R.color.orange
                ));
            }

            @Override
            public void afterTextChanged(Editable s) {}
        };

        et_email.addTextChangedListener(textWatcher);
        et_password.addTextChangedListener(textWatcher);

        btn_enter.setOnClickListener(view -> {
            String email = et_email.getText().toString();
            String pass = et_password.getText().toString();

            if (email.equals("admin") && pass.equals("admin")) {
                Toast.makeText(this, "Вы успешно зарегистрировались", Toast.LENGTH_SHORT).show();
                tv_enter.setVisibility(View.GONE);
                tv_definition.setVisibility(View.GONE);
                tv_forgot_password.setVisibility(View.GONE);
                tv_tap_here.setVisibility(View.GONE);
                til_email.setVisibility(View.GONE);
                til_password.setVisibility(View.GONE);
                btn_enter.setVisibility(View.GONE);
                et_email.setVisibility(View.GONE);
                et_password.setVisibility(View.GONE);
                tv_welcome.setVisibility(View.VISIBLE);
            } else {
                Toast.makeText(this, "Неправильный логин и пароль", Toast.LENGTH_SHORT).show();
            }
        });

    }
}
