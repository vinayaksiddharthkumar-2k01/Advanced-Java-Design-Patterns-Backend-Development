public class MercedesFactory implements CarFactory{

    @Override
    public Car createCar() {
        return new Mercedes();
    }
}
