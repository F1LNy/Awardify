package com.example.Awardify.ViewModel;

import android.app.Application;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.Awardify.API.ApiFactory;
import com.example.Awardify.ActorInfo;
import com.example.Awardify.ActorResponse;
import com.google.firebase.auth.FirebaseAuth;

import java.util.ArrayList;
import java.util.List;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.core.Scheduler;
import io.reactivex.rxjava3.disposables.CompositeDisposable;
import io.reactivex.rxjava3.disposables.Disposable;
import io.reactivex.rxjava3.functions.Action;
import io.reactivex.rxjava3.functions.Consumer;
import io.reactivex.rxjava3.schedulers.Schedulers;
public class ActorSelectViewModel extends AndroidViewModel {

    private FirebaseAuth auth;
    private int page =1;
    private MutableLiveData<List<ActorInfo>> actor = new MutableLiveData();
    private MutableLiveData<Boolean> isLoading = new MutableLiveData<>();
    private CompositeDisposable compositeDisposable = new CompositeDisposable();
    private MutableLiveData<String> error = new MutableLiveData<>();


    public ActorSelectViewModel(@NonNull Application application) {
        super(application);
        auth =FirebaseAuth.getInstance();
    }
    @Override
    protected void onCleared(){
        super.onCleared();
        compositeDisposable.dispose();
    }
    public LiveData<String> getError() {return error;}


    public LiveData<List<ActorInfo>> getActor() {
        return actor;
    }

    public LiveData<Boolean> getIsLoading() {
        return isLoading;
    }
    public void signOut(){
        auth.signOut();
    }
    public void clearActor(){
        actor.setValue(new ArrayList<>());
        page=1;
    }

    public void loadActor(String name){
        Boolean load = isLoading.getValue();
        if(load!=null && load){
            return;
        }
        Disposable dis = ApiFactory.ApiMovie.loadActor(name,page)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .doOnSubscribe(new Consumer<Disposable>() {
                    @Override
                    public void accept(Disposable disposable) throws Throwable {
                        isLoading.setValue(true);
                    }
                })
                .doAfterTerminate(new Action() {
                    @Override
                    public void run() throws Throwable {
                        isLoading.setValue(false);
                    }
                })
                .subscribe(new Consumer<ActorResponse>() {
                    @Override
                    public void accept(ActorResponse actorResponse) throws Throwable {
                        List<ActorInfo> loaded = actor.getValue();
                        if(loaded!=null){
                            loaded.addAll(actorResponse.getActor());
                            actor.setValue(loaded);
                        }else{
                            actor.setValue(actorResponse.getActor());
                        }
                        page++;
                    }
                }, new Consumer<Throwable>() {
                    @Override
                    public void accept(Throwable throwable) throws Throwable {
                        Log.d("MainApi",throwable.toString());
                        error.setValue(throwable.getMessage());
                    }
                });
        compositeDisposable.add(dis);
    }

}
