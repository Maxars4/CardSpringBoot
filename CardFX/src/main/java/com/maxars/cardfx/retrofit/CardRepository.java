package com.maxars.cardfx.retrofit;

import com.maxars.cardfx.dto.ResponseResult;
import com.maxars.cardfx.model.Card;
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

public class CardRepository {
    private ObjectMapper objectMapper;

    private CardService cardService;

    public CardRepository(String token) {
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
        this.cardService = retrofit.create(CardService.class);
    }

    private <T> T getData(Response<ResponseResult<T>> execute) throws IOException {
        if (execute.code() != 200) {
            String message = this.objectMapper.readValue(execute.errorBody().string(), new TypeReference<ResponseResult<T>>() {}).getMessage();

            throw new IllegalArgumentException(message);
        }

        return execute.body().getData();
    }

    public Card post(Card card, long id) throws IOException {
        Response<ResponseResult<Card>> execute = this.cardService.post(id, card).execute();

        return this.getData(execute);
    }

    public List<Card> getAll() throws IOException {
        Response<ResponseResult<List<Card>>> execute = this.cardService.getAll().execute();

        return this.getData(execute);
    }

    public Card get(long id) throws IOException {
        Response<ResponseResult<Card>> execute = this.cardService.get(id).execute();

        return this.getData(execute);
    }

    public List<Card> getByCategoryId(long id) throws IOException {
        Response<ResponseResult<List<Card>>> execute = this.cardService.getByCategoryId(id).execute();

        return this.getData(execute);
    }

    public Card put(Card card) throws IOException {
        Response<ResponseResult<Card>> execute = this.cardService.put(card).execute();

        return this.getData(execute);
    }

    public Card delete(long id) throws IOException {
        Response<ResponseResult<Card>> execute = this.cardService.delete(id).execute();

        return this.getData(execute);
    }
}
