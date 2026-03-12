package com.example.retrofitphotos.api;

import com.example.retrofitphotos.model.Photo;
import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;

public interface ApiService {

    @GET("v2/list?page=1&limit=21")
    Call<List<Photo>> getPhotos();

}
