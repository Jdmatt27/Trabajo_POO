package Clases.Salvaje;

import Clases.Animal;

public abstract class Salvaje extends Animal {
    private boolean carnivoro;

    public Salvaje(String especie, boolean carnivoro) {
        super(especie);
        this.carnivoro = carnivoro;
    }

    public boolean isCarnivoro() {
        return carnivoro;
    }

    public void setCarnivoro(boolean carnivoro) {
        this.carnivoro = carnivoro;
    }

    @Override
    public String toString() {
        return "Salvaje{" +
                "carnivoro=" + carnivoro +
                "} " + super.toString();
    }
}
