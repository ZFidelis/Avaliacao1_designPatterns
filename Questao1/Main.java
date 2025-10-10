public class Main {
    public static void main(String[] args) {
        double kmDistance = 350; 
        double luggageWeight = 50;
        double luggageVolume = 3;

        IFactory landFactory = new LandFactory();
        IFactory airFactory = new AirFactory();
        IFactory seaFactory = new SeaFactory();

        ICalculator landTax = landFactory.createTransport(kmDistance);
        ICalculator airTax = airFactory.createTransport(luggageWeight);
        ICalculator seaTax = seaFactory.createTransport(luggageVolume);

        System.out.println("Tarifa Terrestre: " + landTax.calculate());
        System.out.println("Tarifa Aerea: " + airTax.calculate());
        System.out.println("Tarifa Maritima: " + seaTax.calculate());
    }
}
