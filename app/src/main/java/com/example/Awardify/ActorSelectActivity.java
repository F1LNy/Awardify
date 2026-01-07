package com.example.Awardify;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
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
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.Awardify.API.ApiFactory;
import com.example.Awardify.ViewModel.ActorSelectViewModel;
import com.google.firebase.Firebase;
import com.google.firebase.auth.FirebaseAuth;

import java.util.List;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.core.Scheduler;
import io.reactivex.rxjava3.functions.Consumer;
import io.reactivex.rxjava3.schedulers.Schedulers;


public class ActorSelectActivity extends AppCompatActivity {
    private TextView textViewLogOut;
    private EditText editTextEnterActor;
    private Button buttonFindActor;
    private RecyclerView recyclerViewPosterActor;
    private ActorSelectViewModel viewModel;
    private ActorSelectAdapter adapter;
    private Button buttonClearActor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_actor_select);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        initView();
        adapter=new ActorSelectAdapter();
        viewModel = new ViewModelProvider(this).get(ActorSelectViewModel.class);
        recyclerViewPosterActor.setAdapter(adapter);
        recyclerViewPosterActor.setLayoutManager(new GridLayoutManager(this,2));
        observeView();
        clickSetUp();

    }
    private void clickSetUp(){
        textViewLogOut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                viewModel.signOut();
                Intent intent = LoginActivity.newIntent(ActorSelectActivity.this);
                startActivity(intent);
                finish();
            }
        });
        buttonFindActor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = editTextEnterActor.getText().toString();
                viewModel.loadActor(name);
            }
        });
        adapter.setOnReachListener(new ActorSelectAdapter.OnReachListener() {
            @Override
            public void onReachListener() {
                String name = editTextEnterActor.getText().toString();
                viewModel.loadActor(name);
            }
        });
        adapter.setOnClickImageListener(new ActorSelectAdapter.OnClickImageListener() {
            @Override
            public void onClickImageListener(String name, int id) {
                Intent intent = ActorAwardsActivity
                        .newIntent(ActorSelectActivity.this,name,id);
                startActivity(intent);
            }
        });
        buttonClearActor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                viewModel.clearActor();
            }
        });
    }
    private void observeView(){
        viewModel.getActor().observe(this, new Observer<List<ActorInfo>>() {
            @Override
            public void onChanged(List<ActorInfo> actorInfos) {
                adapter.setActor(actorInfos);
            }
        });
        viewModel.getError().observe(this, new Observer<String>() {
            @Override
            public void onChanged(String s) {
                Toast.makeText(ActorSelectActivity.this,s,Toast.LENGTH_SHORT).show();
            }
        });
    }
    private void initView(){
        textViewLogOut=findViewById(R.id.textViewLogOut);
        editTextEnterActor=findViewById(R.id.editTextEnterActor);
        buttonFindActor = findViewById(R.id.buttonFindActor);
        recyclerViewPosterActor=findViewById(R.id.recyclerViewActor);
        buttonClearActor=findViewById(R.id.buttonClearActor);

    }
    public static Intent newIntent(Context context){
        return new Intent(context,ActorSelectActivity.class);
    }
}