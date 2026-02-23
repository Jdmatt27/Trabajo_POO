package Clases;

public abstract class Animal {
    private String especie;

    public Animal(String especie){
        this.especie = especie;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public abstract void hacerSonido();

    @Override
    public String toString() {
        return "Animal{" +
                "especie='" + especie + '\'' +
                '}';
    }
}
