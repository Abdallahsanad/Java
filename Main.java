public class Main {

    public static void main(String[] args) {

        System.out.println("==============================");
        System.out.println("  QUANTUM CAR FACTORY DEMO   ");
        System.out.println("==============================\n");

        // --- Test 1: Gas Engine Car ---
        System.out.println("--- Test 1: Gas Engine Car ---");
        Car gasCar = CarFactory.createCar(CarFactory.EngineType.GAS);
        gasCar.start();
        gasCar.accelerate();
        gasCar.accelerate();
        gasCar.brake();
        gasCar.stop();
        System.out.println();

        // --- Test 2: Electric Engine Car ---
        System.out.println("--- Test 2: Electric Engine Car ---");
        Car electricCar = CarFactory.createCar(CarFactory.EngineType.ELECTRIC);
        electricCar.start();
        electricCar.accelerate();
        electricCar.brake();
        electricCar.stop();
        System.out.println();

        // --- Test 3: Hybrid Engine Car (switch behavior at 50 km/h) ---
        System.out.println("--- Test 3: Hybrid Engine Car ---");
        Car hybridCar = CarFactory.createCar(CarFactory.EngineType.HYBRID);
        hybridCar.start();
        // Accelerate 3 times: 0 -> 20 -> 40 -> 60 (crosses 50 threshold)
        hybridCar.accelerate(); // 0 -> 20 (Electric)
        hybridCar.accelerate(); // 20 -> 40 (Electric)
        hybridCar.accelerate(); // 40 -> 60 (switches to Gas at 50)
        hybridCar.brake();      // 60 -> 40 (switches back to Electric below 50)
        hybridCar.stop();
        System.out.println();

        // --- Test 4: Replace Engine on Existing Car ---
        System.out.println("--- Test 4: Replace Engine (Gas -> Hybrid) ---");
        Car myCar = CarFactory.createCar(CarFactory.EngineType.GAS);
        myCar.start();
        myCar.accelerate();
        System.out.println("[Main] Replacing engine...");
        CarFactory.replaceEngine(myCar, CarFactory.EngineType.HYBRID);
        myCar.accelerate();
        myCar.stop();
        System.out.println();

        // --- Test 5: Edge Cases ---
        System.out.println("--- Test 5: Edge Cases ---");
        Car edgeCar = CarFactory.createCar(CarFactory.EngineType.ELECTRIC);
        edgeCar.brake();        // brake before start
        edgeCar.start();
        edgeCar.brake();        // brake at speed 0
        edgeCar.start();        // start when already running

        // Push to max speed
        System.out.println("[Main] Pushing to max speed (200 km/h)...");
        for (int i = 0; i < 10; i++) {
            edgeCar.accelerate();
        }
        edgeCar.accelerate();   // should print max speed message
        edgeCar.stop();

        System.out.println("\n==============================");
        System.out.println("         DEMO COMPLETE        ");
        System.out.println("==============================");
    }
}
