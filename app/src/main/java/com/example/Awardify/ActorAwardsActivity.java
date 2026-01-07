package com.example.Awardify;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.Awardify.ViewModel.ActorAwardViewModel;
import com.example.Awardify.ViewModel.ActorSelectViewModel;

import java.util.List;

public class ActorAwardsActivity extends AppCompatActivity {
    private TextView textViewName;
    private RecyclerView recyclerView;
    private final static String TAG_EXTRA_NAME = "ActorName";
    private final static String TAG_EXTRA_ID = "ActorId";
    private ActorAwardAdapter adapter;
    private ActorAwardViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_actor_awards);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        initView();
        String name = getIntent().getStringExtra(TAG_EXTRA_NAME);
        int id = getIntent().getIntExtra(TAG_EXTRA_ID,0);
        textViewName.setText(name);
        adapter=new ActorAwardAdapter();
        viewModel = new ViewModelProvider(this).get(ActorAwardViewModel.class);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        observeView();
        viewModel.loadAwardActor(id);

    }
    private void observeView(){
        viewModel.getAwards().observe(this, new Observer<List<Nomination>>() {
            @Override
            public void onChanged(List<Nomination> nominations) {
                adapter.setAward(nominations);
            }
        });
        viewModel.getError().observe(this, new Observer<String>() {
            @Override
            public void onChanged(String s) {
                Toast.makeText(ActorAwardsActivity.this,s,Toast.LENGTH_SHORT).show();
            }
        });
    }
    private void initView(){
        textViewName=findViewById(R.id.textViewActorNameAward);
        recyclerView=findViewById(R.id.recyclerViewActor);
    }
    public static Intent newIntent(Context context,String name,int id){
        Intent intent = new Intent(context,ActorAwardsActivity.class);
        intent.putExtra(TAG_EXTRA_NAME,name);
        intent.putExtra(TAG_EXTRA_ID,id);
        return intent;
    }
}