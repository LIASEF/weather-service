package com.weather;

import com.weather.controller.WeatherController;
import org.glassfish.jersey.server.ResourceConfig;

// Главный класс приложения WeatherApplication, наследующий от ResourceConfig
public class WeatherApplication extends ResourceConfig {
    public WeatherApplication() {
        // Регистрируем контроллер погоды
        register(WeatherController.class);// Запускает API методы траспоритровка машрутов
    }
}
