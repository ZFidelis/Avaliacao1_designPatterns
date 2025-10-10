public class LandTransport implements ICalculator {
    private double distance;

    public LandTransport(double distance) {
        this.distance = distance;
    }

    @Override
    public double calculate() {
        return distance * 2.5;
    }
}
