package Clases.Domestico;

public final class Gato extends Domestico{

    public Gato(String especie, String dueño, String nombre) {
        super(especie,dueño,nombre);
    }

    @Override
    public void hacerSonido() {
        System.out.println("Miau");
    }
}
