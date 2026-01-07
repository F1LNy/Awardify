package com.example.Awardify.API;

import com.example.Awardify.Model.ActorResponse;
import com.example.Awardify.Model.AwardResponse;

import io.reactivex.rxjava3.core.Single;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.Query;

public interface ApiService {
    String TOKEN="Your Token";
    @GET("search?limit=50")
    @Headers("X-API-KEY:"+TOKEN)
    Single<ActorResponse> loadActor(@Query("query")String name,@Query("page")int page);
    @GET("awards?winning=true")
    @Headers("X-API-KEY:"+TOKEN)
    Single<AwardResponse> loadAward(@Query("personId")int id);


}
