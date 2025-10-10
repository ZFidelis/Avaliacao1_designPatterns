public class AirFactory implements IFactory {

    @Override
    public ICalculator createTransport(double weight) {
        return new AirTransport(weight);
    }

}
