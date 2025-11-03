package com.weather.util;

import com.weather.model.WeatherData;
import org.jfree.chart.ChartFactory;// Для создания "фабрики графиков"
import org.jfree.chart.ChartUtils; // Сохранение экспорт графика в различных форматов
import org.jfree.chart.JFreeChart; // Один график из фабрики форматов
import org.jfree.data.category.DefaultCategoryDataset;// Для работы с данными графика

import java.io.File; // для работы с файлами
import java.io.IOException; // исключения ввода вывода
import java.nio.file.Files; // для работы с путями
import java.nio.file.Path; // для путей
import java.nio.file.Paths; // для создания путей
import java.util.List; // списки

// Класс ChartGenerator для генерации графиков температуры
public class ChartGenerator {

    // Константа для пути к папке с графиками
    private static final String CHARTS_DIR = "src/main/webapp/charts/";

    // Статический метод для генерации графика температуры
    public static String generateTemperatureChart(WeatherData weatherData) throws IOException {
        // Датасет для графика
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        // Список почасовых температур
        List<WeatherData.HourlyTemperature> temperatures = weatherData.getHourlyTemperatures();

        // Добавил данные в датасет
        for (WeatherData.HourlyTemperature temp : temperatures) {
            // Извлек час из временной метки (формат: "2023-10-01T14:00")
            String hour = temp.getTime().split("T")[1].substring(0, 5);
            dataset.addValue(temp.getTemperature(), "Temperature", hour);
        }

        // Линейный график
        JFreeChart chart = ChartFactory.createLineChart(
            "Temperature Forecast for " + weatherData.getCity(),
            "Time",
            "Temperature (°C)",
            dataset
        );

        // Папка для графиков, если не существует
        Path chartsPath = Paths.get(CHARTS_DIR);
        if (!Files.exists(chartsPath)) {
            Files.createDirectories(chartsPath);
        }

        // Имя файла для графика с уникальным идентификатором
        String timestamp = String.valueOf(System.currentTimeMillis());
        String fileName = weatherData.getCity().toLowerCase().replaceAll("[^a-zA-Z0-9]", "_") + "_temperature_chart_" + timestamp + ".png";
        File chartFile = new File(CHARTS_DIR + fileName);

        // Сохранил график как PNG файл
        ChartUtils.saveChartAsPNG(chartFile, chart, 800, 600);

        // Путь к файлу графика
        return "/weather/charts/" + fileName;
    }
}
