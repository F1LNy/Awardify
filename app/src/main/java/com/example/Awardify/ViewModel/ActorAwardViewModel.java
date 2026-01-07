package com.example.Awardify.ViewModel;

import android.app.Application;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.Awardify.API.ApiFactory;
import com.example.Awardify.AwardDoc;
import com.example.Awardify.AwardResponse;
import com.example.Awardify.Nomination;

import java.util.ArrayList;
import java.util.List;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.core.Scheduler;
import io.reactivex.rxjava3.disposables.CompositeDisposable;
import io.reactivex.rxjava3.disposables.Disposable;
import io.reactivex.rxjava3.functions.Action;
import io.reactivex.rxjava3.functions.Consumer;
import io.reactivex.rxjava3.schedulers.Schedulers;

public class ActorAwardViewModel extends AndroidViewModel {
    private MutableLiveData<List<Nomination>> awards = new MutableLiveData();
    private MutableLiveData<Boolean> isLoading = new MutableLiveData<>();
    private MutableLiveData<String> error = new MutableLiveData<>();


    CompositeDisposable compositeDisposable = new CompositeDisposable();
    public ActorAwardViewModel(@NonNull Application application) {
        super(application);
    }
    @Override
    protected void onCleared(){
        super.onCleared();
        compositeDisposable.dispose();
    }
    public LiveData<Boolean> getIsLoading() {
        return isLoading;
    }
    public LiveData<String> getError() {return error;}

    public LiveData<List<Nomination>> getAwards() {
        return awards;
    }
    public void loadAwardActor(int id){
        Boolean loaded = isLoading.getValue();
        if(loaded!=null&&loaded){
            return;
        }
        Disposable dis = ApiFactory.ApiMovie.loadAward(id)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .doOnSubscribe(new Consumer<Disposable>() {
                    @Override
                    public void accept(Disposable disposable) throws Throwable {
                        isLoading.setValue(true);
                    }
                }).doAfterTerminate(new Action() {
                    @Override
                    public void run() throws Throwable {
                        isLoading.setValue(false);
                    }
                }).subscribe(new Consumer<AwardResponse>() {
                    @Override
                    public void accept(AwardResponse awardResponse) throws Throwable {
                        List<AwardDoc> doc = awardResponse.getAward();
                        List<Nomination> nomination = new ArrayList<>();
                       for(AwardDoc awardDoc:doc){
                           nomination.add(awardDoc.getNomination());
                       }
                       awards.setValue(nomination);
                    }
                }, new Consumer<Throwable>() {
                    @Override
                    public void accept(Throwable throwable) throws Throwable {
                        Log.d("Main111",throwable.toString());
                        error.setValue(throwable.getMessage());
                    }
                });
        compositeDisposable.add(dis);

    }
}
