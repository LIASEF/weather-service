package com.weather.model;

import java.time.LocalDateTime;// Для работы с датой  для получения текущемго времени в основном
import java.util.List;

// Класс WeatherData для промежуточнго хранения результатов погоды
public class WeatherData {
    private String city;// гоорд
    private LocalDateTime cachedAt; // когда было сохранено
    private List<HourlyTemperature> hourlyTemperatures;// Список по часовым температур

    // Конструктор для инициализации данных погоды
    public WeatherData(String city, List<HourlyTemperature> hourlyTemperatures) {
        this.city = city;
        this.hourlyTemperatures = hourlyTemperatures;
        this.cachedAt = LocalDateTime.now();
    } // При инициалазиции класса сразу все данные записываются 

    // Ну чтобы поштучно можно было возращать данные с этого класса или изменять введены геттеры  и сетторы

    // Геттер для города
    public String getCity() { return city; }

    // Сеттер для города
    public void setCity(String city) { this.city = city; }

    // Геттер для времени кэширования
    public LocalDateTime getCachedAt() { return cachedAt; }

    // Сеттер для времени кэширования
    public void setCachedAt(LocalDateTime cachedAt) { this.cachedAt = cachedAt; }

    // Геттер для почасовых температур
    public List<HourlyTemperature> getHourlyTemperatures() { return hourlyTemperatures; }

    // Сеттер для почасовых температур
    public void setHourlyTemperatures(List<HourlyTemperature> hourlyTemperatures) {
        this.hourlyTemperatures = hourlyTemperatures;
    }

    // Вложенный класс HourlyTemperature для почасовой температуры
    public static class HourlyTemperature {
        private String time;
        private double temperature;

        // Конструктор для почасовой температуры
        public HourlyTemperature(String time, double temperature) {
            this.time = time;
            this.temperature = temperature;
        } // А это класс описываеющий котроеное время  время и конктсреное температуру объявлены гетерры и сеттеры для созданияи измения этих данных

        // Геттер для времени
        public String getTime() { return time; }

        // Сеттер для времени
        public void setTime(String time) { this.time = time; }

        // Геттер для температуры
        public double getTemperature() { return temperature; }

        // Сеттер для температуры
        public void setTemperature(double temperature) { this.temperature = temperature; }
    }
}
