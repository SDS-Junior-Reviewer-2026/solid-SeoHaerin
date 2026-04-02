package vehicle;

public class Vehicle {

    private final int maxFuel;
    private int remainingFuel;

    public Vehicle(final int maxFuel) {
        this.maxFuel = maxFuel;
        this.remainingFuel = maxFuel;
    }

    public int getMaxFuel() {
        return maxFuel;
    }

    public int getRemainingFuel() {
        return remainingFuel;
    }

    public void accelerate() {
        remainingFuel--;
    }

    public void receiveFuel(final int amount) {
        remainingFuel += amount;
        if (remainingFuel > maxFuel) {
            remainingFuel = maxFuel;
        }
    }
}