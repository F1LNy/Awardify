package com.example.Awardify;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.Awardify.Model.Nomination;
import java.util.ArrayList;
import java.util.List;

public class ActorAwardAdapter extends RecyclerView.Adapter<ActorAwardAdapter.ViewHolderAward> {
    private List<Nomination> awards = new ArrayList<>();
    OnReachListener onReachListener;

    public void setOnReachListener(OnReachListener onReachListener) {
        this.onReachListener = onReachListener;
    }

    public void setAward(List<Nomination> award) {
        this.awards = award;
        notifyDataSetChanged();
    }
    @NonNull
    @Override
    public ViewHolderAward onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view=LayoutInflater.from(parent.getContext()).inflate(R.layout.actor_award,parent,false);
        return new ViewHolderAward(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderAward holder, int position) {
        Nomination nomination = awards.get(position);
        String nomi = nomination.getAward().getTitle();
        int year = nomination.getAward().getYear();
        String full= nomi+", "+year;
        holder.textViewYear.setText(full);
        holder.textViewNomination.setText(nomination.getTitle());
        if(position==awards.size()-10&&onReachListener!=null){
            onReachListener.onReachListener();
        }
    }


    @Override
    public int getItemCount() {
        return awards.size();
    }
    interface OnReachListener{
        void onReachListener();
    }

    public static class ViewHolderAward extends RecyclerView.ViewHolder{
        TextView textViewYear;
        TextView textViewNomination;

        public ViewHolderAward(@NonNull View itemView) {
            super(itemView);
            textViewYear=itemView.findViewById(R.id.textViewYear);
            textViewNomination=itemView.findViewById(R.id.textViewWinner1);
        }
    }
}
