package com.weather.controller;

import com.weather.model.WeatherData;
import com.weather.service.WeatherService;
import com.weather.util.ChartGenerator;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.QueryParam;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.Produces;

import java.io.IOException;


// Класс WeatherController для обработки HTTP запросов погоды
@Path("/weather")
public class WeatherController {


    // @Inject // Удалено для упрощения
    private WeatherService weatherService = new WeatherService();

    // GET метод для получения погоды по городу
    @GET
    @Produces(MediaType.TEXT_HTML)
    public Response getWeather(@QueryParam("city") String city) {
        // Проверил, передан ли параметр city
        if (city == null || city.trim().isEmpty()) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("City parameter is required")
                    .build();
        }

        // Попытался получить данные погоды
        try {
            WeatherData weatherData = weatherService.getWeatherData(city);
            // Сгенерировал график температуры и получил путь к файлу
            String chartUrl = ChartGenerator.generateTemperatureChart(weatherData);

            // Сформировал HTML ответ с данными погоды и графиком
            StringBuilder html = new StringBuilder();
            html.append("<!DOCTYPE html><html><head><title>Weather for ").append(city).append("</title>");
            html.append("<style>");
            html.append("body { font-family: Arial, sans-serif; margin: 20px; background-color: #f0f0f0; }");
            html.append("h1 { color: #333; }");
            html.append("h2 { color: #555; }");
            html.append("ul { list-style-type: none; padding: 0; }");
            html.append("li { background-color: #fff; margin: 5px 0; padding: 10px; border-radius: 5px; box-shadow: 0 2px 4px rgba(0,0,0,0.1); }");
            html.append("img { max-width: 100%; height: auto; border: 1px solid #ccc; border-radius: 5px; box-shadow: 0 2px 4px rgba(0,0,0,0.1); }");
            html.append("</style></head><body>");
            html.append("<h1>Weather Forecast for ").append(city).append("</h1>");
            html.append("<p>Cached at: ").append(weatherData.getCachedAt()).append("</p>");
            html.append("<h2>Hourly Temperatures:</h2><ul>");
            for (WeatherData.HourlyTemperature temp : weatherData.getHourlyTemperatures()) {
                html.append("<li>").append(temp.getTime()).append(": ").append(temp.getTemperature()).append(" &deg;C</li>");
            }
            html.append("</ul>");
            html.append("<h2>Temperature Chart:</h2>");
            html.append("<img src=\"").append(chartUrl).append("\" alt=\"Temperature Chart\" />");
            html.append("</body></html>");

            // Вернул успешный ответ в HTML формате
            return Response.ok(html.toString(), MediaType.TEXT_HTML).build();

        } catch (IOException e) {
            // В случае ошибки вернул 500 с сообщением
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Error fetching weather data: " + e.getMessage())
                    .build();
        }
    }
}
