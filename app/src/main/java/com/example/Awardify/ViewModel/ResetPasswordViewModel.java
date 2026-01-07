package com.example.Awardify.ViewModel;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.FirebaseAuth;

public class ResetPasswordViewModel extends ViewModel {
    private FirebaseAuth auth;
    MutableLiveData<String> error= new MutableLiveData<>();
    MutableLiveData<Boolean> isSuccess = new MutableLiveData<>();

    public LiveData<String> getError() {
        return error;
    }

    public LiveData<Boolean> getIsSuccess() {
        return isSuccess;
    }

    public ResetPasswordViewModel() {
        auth = FirebaseAuth.getInstance();
    }
    public void resetPassword(String email){
        auth.sendPasswordResetEmail(email).addOnFailureListener(new OnFailureListener() {
            @Override
            public void onFailure(@NonNull Exception e) {
                error.setValue(e.getMessage());

            }
        }).addOnSuccessListener(new OnSuccessListener<Void>() {
            @Override
            public void onSuccess(Void unused) {
                isSuccess.setValue(true);
            }
        });
    }
}
