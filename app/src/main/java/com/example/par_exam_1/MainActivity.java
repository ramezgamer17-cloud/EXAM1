package com.example.par_exam_1;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.snackbar.Snackbar;

public class MainActivity extends AppCompatActivity {

    private EditText etEmail, etPassword;
    private Button btnLogin;
    private long backPressedTime = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);

        // 1. التحقق الديناميكي بواسطة TextWatcher
        setupTextWatcher();

        // 2. الانتقال إلى الشاشة الثانية عند الضغط على زر اللوجن
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, ModeActivity.class);
                startActivity(intent);
            }
        });

        // 3. منطق زر الرجوع المخصص (الضغط مرتين للخروج)
        setupCustomExitLogic();
    }

    private void setupTextWatcher() {
        TextWatcher watcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String email = etEmail.getText().toString().trim();
                String password = etPassword.getText().toString();

                // شروط الصلاحية: إيميل صحيح بتركيبة صحيحة، وباسورد لا يقل عن 6 خانات
                boolean isEmailValid = !email.isEmpty() && Patterns.EMAIL_ADDRESS.matcher(email).matches();
                boolean isPasswordValid = password.length() >= 6;

                // تفعيل أو تعطيل الزر بناءً على الشروط
                btnLogin.setEnabled(isEmailValid && isPasswordValid);
            }

            @Override
            public void afterTextChanged(Editable s) {}
        };

        etEmail.addTextChangedListener(watcher);
        etPassword.addTextChangedListener(watcher);
    }

    private void setupCustomExitLogic() {
        // استخدام OnBackPressedDispatcher وهي الطريقة الحديثة المعتمدة بديلة للـ onBackPressed القديمة
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                // إذا كانت الضغطة الثانية خلال ثانيتين (2000 مللي ثانية) يتم الخروج
                if (backPressedTime + 2000 > System.currentTimeMillis()) {
                    finishAffinity(); // إغلاق كافة الأنشطة والتطبيق بالكامل
                } else {
                    View mainView = findViewById(R.id.main_layout);
                    Snackbar.make(mainView, "Press back again to exit", Snackbar.LENGTH_SHORT).show();
                }
                backPressedTime = System.currentTimeMillis();
            }
        });
    }
}