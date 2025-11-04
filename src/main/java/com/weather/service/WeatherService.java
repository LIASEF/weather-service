package com.weather.service;
// Классы для хранения ответов с API
import com.weather.model.GeoCodingResponse;
import com.weather.model.WeatherData;
import com.weather.model.WeatherResponse;
//Для создание однго экземляра класса и подключение обхъявленных моделй через inject
// import jakarta.enterprise.context.ApplicationScoped; // Удалено для упрощения
// import jakarta.inject.Inject; // Удалено для упрощения
// Для преобразования из json-> в java объеткы
import javax.json.bind.Jsonb;
import javax.json.bind.JsonbBuilder;
// Для работы http сервера
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.CloseableHttpResponse;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.io.entity.EntityUtils;
// Инициализуерм список хранения любоых данных билотеку исключенние и еще arraylist для хранения кортеного типа данных
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

// Класс WeatherService для получения данных погоды
public class WeatherService {
    // Константа для URL API погоды
    private static final String WEATHER_API_URL = "https://api.open-meteo.com/v1/forecast";
    // Адресс для получения погоды
    

    // Импортируем  вспомогательные сервисы

    // Инжектировал GeoCodingService для получения координат
    // @Inject // Удалено для упрощения
    private GeoCodingService geoCodingService = new GeoCodingService();

    // Инжектировал CacheService для кэширования данных
    // @Inject // Удалено для упрощения
    private CacheService cacheService = new CacheService();


    // Метод для получения данных погоды по городу
    public WeatherData getWeatherData(String city) throws IOException {

        // Сначала проверил кэш
        WeatherData cachedData = cacheService.get(city);
        if (cachedData != null) {
            return cachedData;
        }

        // Получил координаты города
        GeoCodingResponse.Location location = geoCodingService.getCoordinates(city);
        

        // Сформировал URL для запроса погоды
        String url = WEATHER_API_URL + "?latitude=" + location.getLatitude() +
                    "&longitude=" + location.getLongitude() +
                    "&hourly=temperature_2m";

        // Выполнил HTTP запрос
        try (CloseableHttpClient client = HttpClients.createDefault();
             CloseableHttpResponse response = client.execute(new HttpGet(url))) {// Создаем канал для получения

            // Получил JSON ответ
            String jsonResponse = EntityUtils.toString(response.getEntity());// ответ

            // Десериализовал JSON в объект WeatherResponse
            try (Jsonb jsonb = JsonbBuilder.create()) {// А теперь сохраняем в weatherresonse который хранит этого города данные
                WeatherResponse weatherResponse = jsonb.fromJson(jsonResponse, WeatherResponse.class);
                // 

                // Преобразовал данные в WeatherData
                List<WeatherData.HourlyTemperature> hourlyTemps = new ArrayList<>();// Создаем строгий список
                List<String> times = weatherResponse.getHourly().getTime(); // Записываем время
                List<Double> temperatures = weatherResponse.getHourly().getTemperature_2m();// Записываем температуры

                // Взял следующие 24 часа
                int hoursToShow = Math.min(24, times.size());// Берем только за 24 часа
                for (int i = 0; i < hoursToShow; i++) {
                    hourlyTemps.add(new WeatherData.HourlyTemperature(times.get(i), temperatures.get(i))); // записываем данные в список
                }

                // Объект WeatherData
                WeatherData weatherData = new WeatherData(city, hourlyTemps);// Сохраняем в wetherdata данные о текущем городе за 24 часа

                // Сохранил данные в кэш
                cacheService.put(city, weatherData);// Cохряем в кеш

                return weatherData;
            }
        } catch (Exception e) {
            throw new IOException("Failed to get weather data for city: " + city, e);
        }
    }
}
