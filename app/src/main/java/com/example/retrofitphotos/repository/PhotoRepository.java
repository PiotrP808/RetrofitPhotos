package com.example.retrofitphotos.repository;

import com.example.retrofitphotos.api.ApiClient;
import com.example.retrofitphotos.api.ApiService;
import com.example.retrofitphotos.model.Photo;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;

public class PhotoRepository {

    private ApiService apiService;

    public PhotoRepository() {
        apiService = ApiClient.getClient().create(ApiService.class);
    }

    public void getPhotos(Callback<List<Photo>> callback) {
        Call<List<Photo>> call = apiService.getPhotos();
        call.enqueue(callback);
    }
}
