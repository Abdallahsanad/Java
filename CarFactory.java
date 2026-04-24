public class CarFactory {

    public enum EngineType {
        GAS, ELECTRIC, HYBRID
    }

    public static Car createCar(EngineType type) {
        Engine engine = buildEngine(type);
        System.out.println("[CarFactory] Created new Car with " + engine.getClass().getSimpleName());
        return new Car(engine);
    }

    public static void replaceEngine(Car car, EngineType type) {
        Engine engine = buildEngine(type);
        car.setEngine(engine);
    }

    private static Engine buildEngine(EngineType type) {
        switch (type) {
            case GAS:     return new GasEngine();
            case ELECTRIC: return new ElectricEngine();
            case HYBRID:  return new HybridEngine();
            default: throw new IllegalArgumentException("Unknown engine type: " + type);
        }
    }
}
