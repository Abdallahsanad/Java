public class ElectricEngine implements Engine {
    private int speed = 0;

    @Override
    public void increase() {
        speed++;
        System.out.println("[ElectricEngine] Speed increased to " + speed + " km/h");
    }

    @Override
    public void decrease() {
        if (speed > 0) speed--;
        System.out.println("[ElectricEngine] Speed decreased to " + speed + " km/h");
    }

    @Override
    public int getSpeed() {
        return speed;
    }

    @Override
    public void notifySpeed(int carSpeed) {
        System.out.println("[ElectricEngine] Notified: Car is moving at " + carSpeed + " km/h");
    }
}
