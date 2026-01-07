package com.example.Awardify;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.example.Awardify.ViewModel.RegistrationViewModel;
import com.google.firebase.auth.FirebaseUser;

public class RegistrationActivity extends AppCompatActivity {
    private EditText email;
    private EditText password;
    private EditText nickName;
    private Button buttonReg;
    private RegistrationViewModel viewModel;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_registratoin);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        initView();
        viewModel = new ViewModelProvider(this).get(RegistrationViewModel.class);
        observeView();
        buttonReg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String mail = email.getText().toString();
                String pass = password.getText().toString();
                if(mail.isEmpty()||pass.isEmpty()){
                    Toast.makeText(RegistrationActivity.this,"Введите почту и пароль",Toast.LENGTH_SHORT).show();
                }else{
                    viewModel.signUp(mail, pass, nickName.getText().toString());
                }
            }
        });
    }
    private void observeView(){
        viewModel.getError().observe(this, new Observer<String>() {
            @Override
            public void onChanged(String s) {
                Toast.makeText(RegistrationActivity.this,s,Toast.LENGTH_SHORT).show();
            }
        });
        viewModel.getUser().observe(this, new Observer<FirebaseUser>() {
            @Override
            public void onChanged(FirebaseUser firebaseUser) {
                if(firebaseUser!=null){
                    Intent intent = LoginActivity.newIntent(RegistrationActivity.this);
                    startActivity(intent);
                    finish();

                }
            }
        });


    }


    public static Intent newIntent(Context context){
        return new Intent(context,RegistrationActivity.class);
    }
    private void initView(){
        email=findViewById(R.id.editTextEmailAddressRegistration);
        password=findViewById(R.id.editTextEmailAddressRegPassword);
        nickName=findViewById(R.id.editTextNickName);
        buttonReg=findViewById(R.id.buttonReg);
    }
}