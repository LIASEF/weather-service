package com.weather.service;

import com.weather.model.GeoCodingResponse;// Класс хранящий город и его координаты для преобразований в из json в java объект 
import jakarta.enterprise.context.ApplicationScoped;// Создаение синглтона
import jakarta.json.bind.Jsonb;
import jakarta.json.bind.JsonbBuilder;
import org.apache.hc.client5.http.classic.methods.HttpGet;// Создаение запроса get
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;// Канала для клиента
import org.apache.hc.client5.http.impl.classic.CloseableHttpResponse;// Получение ответа
import org.apache.hc.client5.http.impl.classic.HttpClients;// объявление фабрики чтобы создать канала для клиента
import org.apache.hc.core5.http.io.entity.EntityUtils;// Преобразование ответа в строку

import java.io.IOException;// Для прописи исключений

// Создал класс GeoCodingService для получения координат по названию города
@ApplicationScoped
public class GeoCodingService {
    // Создал константу для URL геокодирования API
    private static final String GEOCODING_API_URL = "https://geocoding-api.open-meteo.com/v1/search";// Откуда получать координаты

    // Создал метод для получения координат города
    public GeoCodingResponse.Location getCoordinates(String city) throws IOException {
        String url = GEOCODING_API_URL + "?name=" + city + "&count=1";

        // Создал HTTP клиент для выполнения запроса
        try (CloseableHttpClient client = HttpClients.createDefault();
             CloseableHttpResponse response = client.execute(new HttpGet(url))) {

            // Получил JSON ответ от API
            String jsonResponse = EntityUtils.toString(response.getEntity()); 

            // Создал Jsonb для десериализации JSON
            try (Jsonb jsonb = JsonbBuilder.create()) {
                GeoCodingResponse geoCodingResponse = jsonb.fromJson(jsonResponse, GeoCodingResponse.class);

                // Проверил, есть ли результаты и вернул первый
                if (geoCodingResponse.getResults() != null && !geoCodingResponse.getResults().isEmpty()) {
                    return geoCodingResponse.getResults().get(0);// Возращаем координаты
                }
            }
        } catch (Exception e) {
            throw new IOException("Failed to get coordinates for city: " + city, e);
        }

        // Если город не найден, выбросил исключение
        throw new IOException("City not found: " + city);
    }
}
