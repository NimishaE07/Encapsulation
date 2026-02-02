class Temperature {
    private double celsius;

    void setCelsius(double value) {
        if (value >= -273.15) {
            celsius = value;
        }
    }

    double getCelsius() {
        return celsius;
    }

    public static void main(String[] args) {
        Temperature t = new Temperature();
        t.setCelsius(25);
        System.out.println(t.getCelsius());
    }
}
