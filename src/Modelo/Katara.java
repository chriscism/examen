package Modelo;

public class Katara extends MaestroUnElemento implements IMaestroAGua {

    public Katara(int energia) {
        super("Katara", "Tribu Agua", "Femenino", 14, true, energia, 5);
    }

    public Katara(String nombre, String nacion, String genero, int edad, boolean estaVivo, int energia, int nivelDeDominio) {
        super(nombre, nacion, genero, edad, estaVivo, energia, nivelDeDominio);
    }

    @Override
    public void atacar() throws ExcepcionEnergia {
        verificarEnergia();
        this.energia -= 10;

        System.out.println("\n" + nombre + " realiza su ataque:");
        controlAgua();
        congelarPersona();

        System.out.println("Energía restante de " + nombre + ": " + this.energia);
    }

    @Override
    public String toFileString() {
        return "Katara," + nombre + "," + nacion + "," + genero + "," + edad + "," + estaVivo + "," + energia + "," + nivelDeDominioSobreSuElemento;
    }
}
