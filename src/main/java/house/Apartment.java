package house;

abstract class Apartment {
    int squareFootage;
    int numberOfBedrooms;

    abstract void setSquareFootage(int sqft);
    public void upgradeBedroomNumber() {
        this.numberOfBedrooms += 1;
    }
}