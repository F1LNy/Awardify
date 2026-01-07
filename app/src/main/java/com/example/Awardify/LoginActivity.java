package com.example.Awardify;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.example.Awardify.ViewModel.LoginViewModel;
import com.example.Awardify.ViewModel.ResetPasswordViewModel;
import com.google.firebase.auth.FirebaseUser;

public class LoginActivity extends AppCompatActivity {
    private EditText email;
    private EditText password;
    private TextView registration;
    private TextView forgotPassword;
    private Button buttonLogin;
    private LoginViewModel viewModel;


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
        initView();
        viewModel = new ViewModelProvider(this).get(LoginViewModel.class);
        setUp();
        observeView();

    }
    private void observeView(){
        viewModel.getError().observe(this, new Observer<String>() {
            @Override
            public void onChanged(String s) {
                Toast.makeText(LoginActivity.this,s,Toast.LENGTH_SHORT).show();
            }
        });
        viewModel.getUser().observe(this, new Observer<FirebaseUser>() {
            @Override
            public void onChanged(FirebaseUser firebaseUser) {
                if (firebaseUser != null) {
                    Intent intent = ActorSelectActivity.newIntent(LoginActivity.this);
                    startActivity(intent);
                    finish();
                }
            }
        });
    }
    private void setUp(){
        registration.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = RegistrationActivity.newIntent(LoginActivity.this);
                startActivity(intent);
            }
        });
        forgotPassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = ResetPasswordActivity.newIntent(LoginActivity.this);
                startActivity(intent);

            }
        });
        buttonLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String emailStr =email.getText().toString();
                String pass = password.getText().toString();
                if(emailStr.isEmpty()&&pass.isEmpty()){
                    Toast.makeText(LoginActivity.this,"Введите пароль и почту",Toast.LENGTH_SHORT).show();
                }else{
                    viewModel.login(emailStr,pass);
                }
            }
        });
    }
    private void initView(){
        email=findViewById(R.id.editTextTextEmailAddressLogin);
        password=findViewById(R.id.editTextPasswordLogin);
        registration =findViewById(R.id.textViewRegister);
        forgotPassword=findViewById(R.id.textViewForgot);
        buttonLogin=findViewById(R.id.buttonLogin);

    }
    public static Intent newIntent(Context context){
        return  new Intent(context, LoginActivity.class);

    }
}