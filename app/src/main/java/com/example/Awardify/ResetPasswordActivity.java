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

import com.example.Awardify.ViewModel.ResetPasswordViewModel;

public class ResetPasswordActivity extends AppCompatActivity {
    private EditText email;
    private Button buttonReset;
    private ResetPasswordViewModel viewModel;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_reset_password);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        initView();
        viewModel = new ViewModelProvider(this).get(ResetPasswordViewModel.class);
        observeView();
        String str = email.getText().toString();
        buttonReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(str.isEmpty()){
                    Toast.makeText(ResetPasswordActivity.this,"Введите почту",Toast.LENGTH_SHORT).show();
                }else{
                    viewModel.resetPassword(email.getText().toString());
                }
            }
        });
    }
    private void observeView(){
        viewModel.getError().observe(this, new Observer<String>() {
            @Override
            public void onChanged(String s) {
                if(s!=null){
                    Toast.makeText(ResetPasswordActivity.this, s,Toast.LENGTH_SHORT).show();
                }
            }
        });
        viewModel.getIsSuccess().observe(this, new Observer<Boolean>() {
            @Override
            public void onChanged(Boolean aBoolean) {
                Intent intent = LoginActivity.newIntent(ResetPasswordActivity.this);
                startActivity(intent);
                finish();
            }
        });
    }
    private void initView(){
        email=findViewById(R.id.editTextEmailAddressReset);
        buttonReset=findViewById(R.id.buttonResetPassword);
    }
    public static Intent newIntent(Context context){
        return new Intent(context, ResetPasswordActivity.class);
    }


}