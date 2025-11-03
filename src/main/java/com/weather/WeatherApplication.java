package com.weather;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.weather.controller.WeatherController;
import org.glassfish.jersey.jackson.JacksonFeature;
import org.glassfish.jersey.server.ResourceConfig;

// Главный класс приложения WeatherApplication, наследующий от ResourceConfig
public class WeatherApplication extends ResourceConfig {
    public WeatherApplication() {
        // Регистрируем JacksonFeature
        register(JacksonFeature.class);// Регистриуем преобразователь в java объекты


        ObjectMapper mapper = new ObjectMapper();// Создаем настройку для преобразования
        mapper.registerModule(new JavaTimeModule());// Для преобразование даты из json
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);// Отключаем преобразование в миллисекунду в обработчике

     
        register(new JacksonObjectMapperProvider(mapper));// Регисрируем такой преобразователь

        // Регистрируем контроллер погоды
        register(WeatherController.class);// Запускает API методы траспоритровка машрутов
    }
}
