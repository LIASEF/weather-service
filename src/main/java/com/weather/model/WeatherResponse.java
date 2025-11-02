package com.weather.model;

import java.util.List;

// Создал класс WeatherResponse для обработки ответа погоды
public class WeatherResponse {
    private Hourly hourly;// с переменная для храненя погоды тиа хорли т.е почасовая

    // Создал геттер для почасовых данных
    public Hourly getHourly() { return hourly; }// Чтобы вернуть данные

    // Создал сеттер для почасовых данных
    public void setHourly(Hourly hourly) { this.hourly = hourly; } // Изменить данные

    // Создал вложенный класс Hourly для почасовых данных
    public static class Hourly {// Это вложенные класс какие кортено данные возращает верхний
        private List<String> time;// Список времени
        private List<Double> temperature_2m;// Список к этому списку с погодой в этот момент
        // Далее конструкция аналогична как с координатми либо возращаем либо меняем данные этих двух переменных

        // Создал геттер для времени
        public List<String> getTime() { return time; }

        // Создал сеттер для времени
        public void setTime(List<String> time) { this.time = time; }

        // Создал геттер для температуры на 2м
        public List<Double> getTemperature_2m() { return temperature_2m; }

        // Создал сеттер для температуры на 2м
        public void setTemperature_2m(List<Double> temperature_2m) {
            this.temperature_2m = temperature_2m;
        }
    }
}
