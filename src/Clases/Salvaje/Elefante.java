package Clases.Salvaje;

public final class Elefante extends Salvaje{

    public Elefante(String especie, boolean carnivoro) {
        super(especie, carnivoro);
    }

    @Override
    public void hacerSonido() {
        System.out.println("Elefante_sonido.mp3");
    }
}
