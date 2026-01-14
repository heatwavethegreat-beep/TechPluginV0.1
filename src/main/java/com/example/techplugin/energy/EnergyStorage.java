package com.example.techplugin.energy;

public class EnergyStorage {

    private int energy;
    private int maxEnergy;

    public EnergyStorage(int maxEnergy) {
        this.maxEnergy = maxEnergy;
        this.energy = 0;
    }

    public int getEnergy() {
        return energy;
    }

    public int getMaxEnergy() {
        return maxEnergy;
    }

    public void setEnergy(int energy) {
        if (energy < 0)
            energy = 0;
        if (energy > maxEnergy)
            energy = maxEnergy;
        this.energy = energy;
    }

    public int receiveEnergy(int amount) {
        int space = maxEnergy - energy;
        int toAdd = Math.min(space, amount);
        energy += toAdd;
        return toAdd;
    }

    public int extractEnergy(int amount) {
        int toRemove = Math.min(energy, amount);
        energy -= toRemove;
        return toRemove;
    }
}
