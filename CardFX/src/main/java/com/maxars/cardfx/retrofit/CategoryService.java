package com.maxars.cardfx.retrofit;

import com.maxars.cardfx.dto.ResponseResult;
import com.maxars.cardfx.model.Category;
import retrofit2.Call;
import retrofit2.http.*;

import java.util.List;

public interface CategoryService {
    @POST("category/{userId}")
    Call<ResponseResult<Category>> post(@Path("userId") long userId, @Body Category category);

    @GET("category/user/{userId}")
    Call<ResponseResult<List<Category>>> getByUserId(@Path("userId") long userId);

    @GET("category")
    Call<ResponseResult<List<Category>>> getAll();

    @GET("category/{id}")
    Call<ResponseResult<Category>> get(@Path("id") long id);

    @PUT("category")
    Call<ResponseResult<Category>> put(@Body Category category);

    @DELETE("category/{id}")
    Call<ResponseResult<Category>> delete(@Path("id") long id);
}
