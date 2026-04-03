public class Temperature {

    private double celsius;

    public Temperature(double celsius) {
        this.celsius = celsius;
    }

// Metode:
    public double toFahrenheit() {

        return celsius * 9/5 + 32;
    }

    public double toKelvin() {
        return celsius + 273.15;
    }

    public void displayValors() {
        System.out.println(celsius);
        System.out.println(toFahrenheit());
        System.out.println(toKelvin());
    }

}
