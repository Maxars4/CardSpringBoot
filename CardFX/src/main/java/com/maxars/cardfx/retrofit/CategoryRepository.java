package com.maxars.cardfx.retrofit;

import com.maxars.cardfx.dto.ResponseResult;
import com.maxars.cardfx.model.Category;
import com.maxars.cardfx.security.BasicAuthInterceptor;
import com.maxars.cardfx.util.Constants;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import okhttp3.OkHttpClient;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.jackson.JacksonConverterFactory;

import java.io.IOException;
import java.util.List;

public class CategoryRepository {
    private ObjectMapper objectMapper;

    private CategoryService categoryService;

    public CategoryRepository(String token) {
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());
        OkHttpClient client = new OkHttpClient.Builder()
                .addInterceptor(new BasicAuthInterceptor(token))
                .build();
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(Constants.SERVER_URL)
                .addConverterFactory(JacksonConverterFactory.create(this.objectMapper))
                .client(client)
                .build();
        this.categoryService = retrofit.create(CategoryService.class);
    }

    private <T> T getData(Response<ResponseResult<T>> execute) throws IOException {
        if (execute.code() != 200) {
            String message = this.objectMapper.readValue(execute.errorBody().string(), new TypeReference<ResponseResult<T>>() {}).getMessage();

            throw new IllegalArgumentException(message);
        }

        return execute.body().getData();
    }

    public Category post(Category category, long id) throws IOException {
        Response<ResponseResult<Category>> execute = this.categoryService.post(id, category).execute();

        return this.getData(execute);
    }

    public List<Category> getAll() throws IOException {
        Response<ResponseResult<List<Category>>> execute = this.categoryService.getAll().execute();

        return this.getData(execute);
    }

    public Category get(long id) throws IOException {
        Response<ResponseResult<Category>> execute = this.categoryService.get(id).execute();

        return this.getData(execute);
    }

    public List<Category> getByUserId(long id) throws IOException {
        Response<ResponseResult<List<Category>>> execute = this.categoryService.getByUserId(id).execute();

        return this.getData(execute);
    }

    public Category put(Category category) throws IOException {
        Response<ResponseResult<Category>> execute = this.categoryService.put(category).execute();

        return this.getData(execute);
    }

    public Category delete(long id) throws IOException {
        Response<ResponseResult<Category>> execute = this.categoryService.delete(id).execute();

        return this.getData(execute);
    }
}
