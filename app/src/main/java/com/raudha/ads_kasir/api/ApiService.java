package com.raudha.ads_kasir.api;

import com.raudha.ads_kasir.models.CategoryResponse;
import com.raudha.ads_kasir.models.LoginResponse;
import com.raudha.ads_kasir.models.ProductResponse;
import com.raudha.ads_kasir.models.TransactionResponse;
import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface ApiService {
    // AUTH
    @FormUrlEncoded
    @POST("login")
    Call<LoginResponse> login(
            @Field("email") String email,
            @Field("password") String password
    );

    // PRODUCTS
    @GET("products")
    Call<ProductResponse> getProducts(@Query("page") int page);

    // CATEGORIES
    @GET("categories")
    Call<CategoryResponse> getCategories();

    // TRANSACTIONS
    @GET("transactions")
    Call<TransactionResponse> getTransactions(@Query("page") int page);
}