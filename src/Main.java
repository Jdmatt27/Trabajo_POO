import Clases.Domestico.Gato;
import Clases.Salvaje.Elefante;

public class Main {
    public static void main(String[] args) {
        Gato gato = new Gato("gato","Carlos", "Toño");
        Elefante elefante = new Elefante("elefante", false);

        gato.hacerSonido();
        gato.acariciar();

        System.out.println(gato.toString());
        System.out.println(elefante.toString());
    }
}