public class LandFactory implements IFactory {

    @Override
    public ICalculator createTransport(double distance) {
        return new LandTransport(distance);
    }
}