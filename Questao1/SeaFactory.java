public class SeaFactory implements IFactory {

    @Override
    public ICalculator createTransport(double volume) {
        return new SeaTransport(volume);
    }
}