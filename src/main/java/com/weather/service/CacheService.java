package com.weather.service;

import com.weather.model.WeatherData; // модель для хранения данных текущего запроса пользователя
import jakarta.enterprise.context.ApplicationScoped;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit; // Единицы измерения времени
import java.util.Map;//  костуркция ключ - значение
import java.util.concurrent.ConcurrentHashMap;// Для работы с коллекцией мап странспартировка данных

// Создал класс CacheService для кэширования данных погоды
@ApplicationScoped
public class CacheService {
    // Создал карту для хранения кэшированных данных
    private final Map<String, WeatherData> cache = new ConcurrentHashMap<>();

    // Создал константу для времени жизни кэша в минутах
    private static final int CACHE_TTL_MINUTES = 15;

    // Создал метод для получения данных из кэша по городу
    public WeatherData get(String city) {
        WeatherData data = cache.get(city.toLowerCase());
        if (data != null && !isExpired(data)) {
            return data;
        }
        return null;
    }

    // Создал метод для сохранения данных в кэш
    public void put(String city, WeatherData data) {
        cache.put(city.toLowerCase(), data);
    }

    // Создал приватный метод для проверки истечения срока кэша
    private boolean isExpired(WeatherData data) {
        long minutesPassed = ChronoUnit.MINUTES.between(data.getCachedAt(), LocalDateTime.now());
        return minutesPassed >= CACHE_TTL_MINUTES;
    }

    // Создал метод для очистки всего кэша
    public void clear() {
        cache.clear();
    }
}
