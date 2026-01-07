package com.example.Awardify;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.Awardify.Model.ActorInfo;

import java.util.ArrayList;
import java.util.List;

public class ActorSelectAdapter extends RecyclerView.Adapter<ActorSelectAdapter.ViewHolderActor> {
    private List<ActorInfo> actor = new ArrayList<>();
    private OnClickImageListener onClickImageListener ;
    private OnReachListener onReachListener;

    public void setOnReachListener(OnReachListener onReachListener) {
        this.onReachListener = onReachListener;
    }

    public void setOnClickImageListener(OnClickImageListener onClickImageListener) {
        this.onClickImageListener = onClickImageListener;
    }


    public void setActor(List<ActorInfo> actor) {
        this.actor = actor;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolderActor onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.actor_item,parent,false);
        return new ViewHolderActor(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderActor holder, int position) {
        ActorInfo actorInfo = actor.get(position);
        String photoUrl = getFixedPhotoUrl(actorInfo.getPhoto());
        Glide.with(holder.itemView).load(photoUrl).into(holder.imageView);
        String name;
        int age = actorInfo.getAge();
        if(actorInfo.getName().isEmpty()){
            name=actorInfo.getEngName();
        }else{
            name = actorInfo.getName();
        }
        String full = name+" "+age;
        int id = actorInfo.getId();
        holder.textView.setText(full);
        if(position==actor.size()-10&&onReachListener!=null){
            onReachListener.onReachListener();
        }
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(onClickImageListener!=null){
                    onClickImageListener.onClickImageListener(full,id);
                }

            }
        });
    }

    @Override
    public int getItemCount() {
        return actor.size();
    }
    private String getFixedPhotoUrl(String originalUrl) {
        // 1. Если фото нет вообще
        if (originalUrl == null ||
                originalUrl.isEmpty() ||
                originalUrl.equals("null") ||
                originalUrl.trim().length() == 0) {
            return "https://st.kp.yandex.net/images/actor_iphone/iphone360_138005.jpg";
        }

        // 2. Исправляем дублированный "https:https://"
        String fixedUrl = originalUrl;

        if (fixedUrl.startsWith("https:https://")) {
            fixedUrl = fixedUrl.replace("https:https://", "https://");
        }
        else if (fixedUrl.startsWith("http:http://")) {
            fixedUrl = fixedUrl.replace("http:http://", "http://");
        }
        else if (fixedUrl.startsWith("https://https://")) {
            fixedUrl = fixedUrl.replace("https://https://", "https://");
        }
        // Добавляем другие возможные варианты
        else if (!fixedUrl.startsWith("http://") && !fixedUrl.startsWith("https://")) {
            // Если URL без протокола вообще
            fixedUrl = "https://" + fixedUrl;
        }
        return fixedUrl;
    }
    interface OnClickImageListener{
        void onClickImageListener(String name , int id);


    }
    interface OnReachListener{
        void onReachListener();
    }

    public static class ViewHolderActor extends RecyclerView.ViewHolder{
        private ImageView imageView;
        private TextView textView;

        public ViewHolderActor(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.imageViewPoster);
            textView=itemView.findViewById(R.id.textViewNameAgeActor);
        }
    }
}
