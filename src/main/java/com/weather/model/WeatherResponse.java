package com.weather.model;

import java.util.List;

// Класс WeatherResponse для обработки ответа погоды
public class WeatherResponse {
    private Hourly hourly;// с переменная для храненя погоды тиа хорли т.е почасовая

    // Геттер для почасовых данных
    public Hourly getHourly() { return hourly; }// Чтобы вернуть данные

    // Сеттер для почасовых данных
    public void setHourly(Hourly hourly) { this.hourly = hourly; } // Изменить данные

    // Вложенный класс Hourly для почасовых данных
    public static class Hourly {// Это вложенные класс какие кортено данные возращает верхний
        private List<String> time;// Список времени
        private List<Double> temperature_2m;// Список к этому списку с погодой в этот момент
        // Далее конструкция аналогична как с координатми либо возращаем либо меняем данные этих двух переменных

        // Геттер для времени
        public List<String> getTime() { return time; }

        // Сеттер для времени
        public void setTime(List<String> time) { this.time = time; }

        // Геттер для температуры на 2м
        public List<Double> getTemperature_2m() { return temperature_2m; }

        // Сеттер для температуры на 2м
        public void setTemperature_2m(List<Double> temperature_2m) {
            this.temperature_2m = temperature_2m;
        }
    }
}
