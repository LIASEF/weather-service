package com.weather.model;

import java.time.LocalDateTime;// Для работы с датой  для получения текущемго времени в основном
import java.util.List;

// Создал класс WeatherData для промежуточнго хранения результатов погоды
public class WeatherData {
    private String city;// гоорд
    private LocalDateTime cachedAt; // когда было сохранено
    private List<HourlyTemperature> hourlyTemperatures;// Список по часовым температур

    // Создал конструктор для инициализации данных погоды
    public WeatherData(String city, List<HourlyTemperature> hourlyTemperatures) {
        this.city = city;
        this.hourlyTemperatures = hourlyTemperatures;
        this.cachedAt = LocalDateTime.now();
    } // При инициалазиции класса сразу все данные записываются 

    // Ну чтобы поштучно можно было возращать данные с этого класса или изменять введены геттеры  и сетторы

    // Создал геттер для города
    public String getCity() { return city; }

    // Создал сеттер для города
    public void setCity(String city) { this.city = city; }

    // Создал геттер для времени кэширования
    public LocalDateTime getCachedAt() { return cachedAt; }

    // Создал сеттер для времени кэширования
    public void setCachedAt(LocalDateTime cachedAt) { this.cachedAt = cachedAt; }

    // Создал геттер для почасовых температур
    public List<HourlyTemperature> getHourlyTemperatures() { return hourlyTemperatures; }

    // Создал сеттер для почасовых температур
    public void setHourlyTemperatures(List<HourlyTemperature> hourlyTemperatures) {
        this.hourlyTemperatures = hourlyTemperatures;
    }

    // Создал вложенный класс HourlyTemperature для почасовой температуры
    public static class HourlyTemperature {
        private String time;
        private double temperature;

        // Создал конструктор для почасовой температуры
        public HourlyTemperature(String time, double temperature) {
            this.time = time;
            this.temperature = temperature;
        } // А это класс описываеющий котроеное время  время и конктсреное температуру объявлены гетерры и сеттеры для созданияи измения этих данных

        // Создал геттер для времени
        public String getTime() { return time; }

        // Создал сеттер для времени
        public void setTime(String time) { this.time = time; }

        // Создал геттер для температуры
        public double getTemperature() { return temperature; }

        // Создал сеттер для температуры
        public void setTemperature(double temperature) { this.temperature = temperature; }
    }
}
