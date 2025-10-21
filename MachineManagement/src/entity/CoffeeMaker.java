package entity;

import enums.MachineType;

public class CoffeeMaker extends Machine {
    private double waterCapacityLiters;
    private double coffeeCapacityLiters;

    public CoffeeMaker(int id, String name, String ownerName, String operatingSystem,
                       double waterCapacityLiters, double coffeeCapacityLiters) {
        super(id, name, ownerName, operatingSystem, MachineType.COFFEE_MAKER);
        this.waterCapacityLiters = waterCapacityLiters;
        this.coffeeCapacityLiters = coffeeCapacityLiters;
    }

    public double getWaterCapacityLiters() {
        return waterCapacityLiters;
    }

    public void setWaterCapacityLiters(double waterCapacityLiters) {
        this.waterCapacityLiters = waterCapacityLiters;
    }

    public double getCoffeeCapacityLiters() {
        return coffeeCapacityLiters;
    }

    public void setCoffeeCapacityLiters(double coffeeCapacityLiters) {
        this.coffeeCapacityLiters = coffeeCapacityLiters;
    }

}
