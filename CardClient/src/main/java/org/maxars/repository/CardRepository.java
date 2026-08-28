package org.maxars.repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.maxars.dto.ResponseResult;
import org.maxars.model.Card;
import org.maxars.util.Constants;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

public class CardRepository {
    private ObjectMapper objectMapper = new ObjectMapper();

    {
        this.objectMapper.registerModule(new JavaTimeModule());
    }

    private <T> InputStream getData(String link, String method, T value) throws IOException {
        URL url = new URL(link);
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setRequestMethod(method);
        httpURLConnection.setRequestProperty("content-type", "application/json;charset=utf-8");
        httpURLConnection.setDoOutput(true);
        try(BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream())) {
            this.objectMapper.writeValue(bufferedOutputStream, value);
            if (httpURLConnection.getResponseCode() != 200) {
                try(BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()))) {
                    ResponseResult<String> responseResult = this.objectMapper.readValue(bufferedReader, new TypeReference<>() {});
                    throw new IllegalArgumentException(responseResult.getMessage());
                }
            }
        }
        return httpURLConnection.getInputStream();
    }

    private InputStream getData(String link, String method) throws IOException {
        URL url = new URL(link);
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setRequestMethod(method);
        if (httpURLConnection.getResponseCode() != 200) {
            try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()))) {
                ResponseResult<String> responseResult = this.objectMapper.readValue(bufferedReader, new TypeReference<>() {});
                throw new IllegalArgumentException(responseResult.getMessage());
            }
        }
        return httpURLConnection.getInputStream();
    }

    public List<Card> getCardList() throws IOException {
        try (InputStream inputStream = getData(Constants.SERVER_URL + "/card", "GET")) {
            ResponseResult<List<Card>> responseResult = this.objectMapper.readValue(inputStream, new TypeReference<>() {});
            return responseResult.getData();
        }
    }



    public Card getById(long id) throws IOException {
        try (InputStream inputStream = getData(Constants.SERVER_URL + "/card?id=" + id, "GET")) {
            ResponseResult<Card> responseResult = this.objectMapper.readValue(inputStream, new TypeReference<>() {});
            return responseResult.getData();
        }
    }

    public Card add(Card card) throws IOException {
        try (InputStream inputStream = getData(Constants.SERVER_URL + "/card", "POST", card)) {
            ResponseResult<Card> responseResult = this.objectMapper.readValue(inputStream, new TypeReference<>() {});
            return responseResult.getData();
        }
    }

    public Card update(Card card) throws IOException {
        try (InputStream inputStream = getData(Constants.SERVER_URL + "/card", "PUT", card)) {
            ResponseResult<Card> responseResult = this.objectMapper.readValue(inputStream, new TypeReference<>() {});
            return responseResult.getData();
        }
    }

    public Card delete(long id) throws IOException {
        try (InputStream inputStream = getData(Constants.SERVER_URL + "/card?id=" + id, "DELETE")) {
            ResponseResult<Card> responseResult = this.objectMapper.readValue(inputStream, new TypeReference<>() {});
            return responseResult.getData();
        }
    }
}
