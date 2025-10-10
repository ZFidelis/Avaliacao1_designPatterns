public class SeaTransport implements ICalculator {
    private double volume;

    public SeaTransport(double volume) {
        this.volume = volume;
    }

    @Override
    public double calculate() {
        return volume * 300.0;
    }

}
