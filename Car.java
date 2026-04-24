public class Car {
    private Engine engine;
    private int speed = 0;
    private boolean running = false;

    public Car(Engine engine) {
        this.engine = engine;
    }

    public void setEngine(Engine engine) {
        this.engine = engine;
        System.out.println("[Car] Engine replaced with: " + engine.getClass().getSimpleName());
    }

    public Engine getEngine() {
        return engine;
    }

    public void start() {
        if (running) {
            System.out.println("[Car] Already running.");
            return;
        }
        speed = 0;
        running = true;
        System.out.println("[Car] Started. Speed: " + speed + " km/h");
    }

    public void stop() {
        if (!running) {
            System.out.println("[Car] Already stopped.");
            return;
        }
        // Bring engine speed to 0 before stopping
        while (speed > 0) {
            brake();
        }
        running = false;
        System.out.println("[Car] Stopped.");
    }

    public void accelerate() {
        if (!running) {
            System.out.println("[Car] Cannot accelerate. Car is not running.");
            return;
        }
        if (speed >= 200) {
            System.out.println("[Car] Max speed (200 km/h) reached. Cannot accelerate further.");
            return;
        }
        int steps = Math.min(20, 200 - speed);
        for (int i = 0; i < steps; i++) {
            speed++;
            engine.increase();
        }
        engine.notifySpeed(speed);
        System.out.println("[Car] Accelerated to " + speed + " km/h");
    }

    public void brake() {
        if (!running) {
            System.out.println("[Car] Car is not running.");
            return;
        }
        if (speed <= 0) {
            System.out.println("[Car] Already at 0 km/h.");
            return;
        }
        int steps = Math.min(20, speed);
        for (int i = 0; i < steps; i++) {
            speed--;
            engine.decrease();
        }
        engine.notifySpeed(speed);
        System.out.println("[Car] Braked to " + speed + " km/h");
    }

    public int getSpeed() {
        return speed;
    }
}
