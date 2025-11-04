package com.weather.service;

import com.weather.model.WeatherData; // модель для хранения данных текущего запроса пользователя
// import jakarta.enterprise.context.ApplicationScoped; // Удалено для упрощения
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit; // Единицы измерения времени
import java.util.Map;//  костуркция ключ - значение
import java.util.concurrent.ConcurrentHashMap;// Для работы с коллекцией мап странспартировка данных

// Класс CacheService для кэширования данных погоды
public class CacheService {
    // Карта для хранения кэшированных данных
    private final Map<String, WeatherData> cache = new ConcurrentHashMap<>();

    // Константа для времени жизни кэша в минутах
    private static final int CACHE_TTL_MINUTES = 15;

    // Метод для получения данных из кэша по городу
    public WeatherData get(String city) {
        WeatherData data = cache.get(city.toLowerCase());
        if (data != null && !isExpired(data)) {
            return data;
        }
        return null;
    }

    // Метод для сохранения данных в кэш
    public void put(String city, WeatherData data) {
        cache.put(city.toLowerCase(), data);
    }

    // Приватный метод для проверки истечения срока кэша
    private boolean isExpired(WeatherData data) {
        long minutesPassed = ChronoUnit.MINUTES.between(data.getCachedAt(), LocalDateTime.now());
        return minutesPassed >= CACHE_TTL_MINUTES;
    }

    // Метод для очистки всего кэша
    public void clear() {
        cache.clear();
    }
}
