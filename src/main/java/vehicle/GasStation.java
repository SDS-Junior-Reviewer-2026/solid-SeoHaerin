package vehicle;

public class GasStation {

    public void refuel(final Vehicle vehicle) {
        int needFuel = vehicle.getMaxFuel() - vehicle.getRemainingFuel();
        if (needFuel > 0) {
            vehicle.receiveFuel(needFuel);
        }
    }
}