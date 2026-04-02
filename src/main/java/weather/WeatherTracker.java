package weather;

public class WeatherTracker {
    String currentConditions;
    private Notifier notifier;

    public void setCurrentConditions(String weatherDescription) {
        this.currentConditions = weatherDescription;
        if (weatherDescription == "rainy") {
            String alert = notifier.generateWeatherAlert(weatherDescription);
            System.out.print(alert);
        }
        if (weatherDescription == "sunny") {
            String alert = notifier.generateWeatherAlert(weatherDescription);
            System.out.print(alert);
        }
    }
}