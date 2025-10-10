public class AirTransport implements ICalculator {
    private double weight;

    public AirTransport(double weight) {
        this.weight = weight;
    }

    @Override
    public double calculate() {
        return weight * 10;
    }
}
