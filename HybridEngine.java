public class HybridEngine implements Engine {
    private final GasEngine gasEngine = new GasEngine();
    private final ElectricEngine electricEngine = new ElectricEngine();
    private Engine activeEngine;
    private int speed = 0;

    public HybridEngine() {
        // Start with electric (speed is 0, which is below 50)
        activeEngine = electricEngine;
        System.out.println("[HybridEngine] Initialized with ElectricEngine (speed < 50)");
    }

    private void switchIfNeeded(int carSpeed) {
        if (carSpeed < 50 && activeEngine != electricEngine) {
            activeEngine = electricEngine;
            System.out.println("[HybridEngine] Switched to ElectricEngine (speed < 50)");
        } else if (carSpeed >= 50 && activeEngine != gasEngine) {
            activeEngine = gasEngine;
            System.out.println("[HybridEngine] Switched to GasEngine (speed >= 50)");
        }
    }

    @Override
    public void increase() {
        speed++;
        switchIfNeeded(speed);
        activeEngine.increase();
    }

    @Override
    public void decrease() {
        if (speed > 0) speed--;
        switchIfNeeded(speed);
        activeEngine.decrease();
    }

    @Override
    public int getSpeed() {
        return speed;
    }

    @Override
    public void notifySpeed(int carSpeed) {
        switchIfNeeded(carSpeed);
        activeEngine.notifySpeed(carSpeed);
    }
}
