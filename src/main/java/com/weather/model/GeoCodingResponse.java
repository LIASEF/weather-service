package com.weather.model;
// Класс для работы со списками
import java.util.List;

// Класс GeoCodingResponse для обработки ответа геокодирования
public class GeoCodingResponse {
    private List<Location> results;// Переменная хранящая методы для работы со списком

    // Геттер для списка результатов
    public List<Location> getResults() { return results; }// Геттер для возрата текущего города и координат (возращет вложенный класс с полями города)

    // Сеттер для списка результатов
    public void setResults(List<Location> results) { this.results = results; }// сеттер для измения текущгое результата если надо прилсать новый

    // Вложенный класс Location для хранения данных города и его координат
    public static class Location {
        private String name;
        private double latitude;
        private double longitude;
        private String country;
        // Поля то есть имя города страна ширина и долгота
        // Гетеры и сеттеры для возрата или записи данных с API в эти переменные
        

        // Геттер для имени
        public String getName() { return name; }

        // Сеттер для имени
        public void setName(String name) { this.name = name; }

        // Геттер для широты
        public double getLatitude() { return latitude; }

        // Сеттер для широты
        public void setLatitude(double latitude) { this.latitude = latitude; }

        // Геттер для долготы
        public double getLongitude() { return longitude; }

        // Сеттер для долготы
        public void setLongitude(double longitude) { this.longitude = longitude; }

        // Геттер для страны
        public String getCountry() { return country; }

        // Сеттер для страны
        public void setCountry(String country) { this.country = country; }
    }
}
