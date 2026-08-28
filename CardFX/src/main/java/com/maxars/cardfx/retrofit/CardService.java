package com.maxars.cardfx.retrofit;

import com.maxars.cardfx.dto.ResponseResult;
import com.maxars.cardfx.model.Card;
import retrofit2.Call;
import retrofit2.http.*;

import java.util.List;

public interface CardService {
    @POST("card/{categoryId}")
    Call<ResponseResult<Card>> post(@Path("categoryId") long categoryId, @Body Card card);

    @GET("card/category/{categoryId}")
    Call<ResponseResult<List<Card>>> getByCategoryId(@Path("categoryId") long categoryId);

    @GET("card/user/{userId}")
    Call<ResponseResult<List<Card>>> getByUserId(@Path("userId") long userId);

    @GET("card")
    Call<ResponseResult<List<Card>>> getAll();

    @GET("card/{id}")
    Call<ResponseResult<Card>> get(@Path("id") long id);

    @PUT("card")
    Call<ResponseResult<Card>> put(@Body Card card);

    @DELETE("card/{id}")
    Call<ResponseResult<Card>> delete(@Path("id") long id);
}
