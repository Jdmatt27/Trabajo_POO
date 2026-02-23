package Clases.Domestico;

import Clases.Animal;

public abstract class Domestico extends Animal {

    private String nombre;
    private String dueño;

    public Domestico(String especie, String dueño, String nombre) {
        super(especie);
        this.dueño = dueño;
        this.nombre = nombre;
    }

    public String getDueño() {
        return dueño;
    }

    public void setDueño(String dueño) {
        this.dueño = dueño;
    }

    public void acariciar(){
        System.out.println(this.dueño+" acaricia a "+this.nombre);
    }

    @Override
    public String toString() {
        return "Domestico{" +
                "nombre='" + nombre + '\'' +
                ", dueño='" + dueño + '\'' +
                "} " + super.toString();
    }
}
