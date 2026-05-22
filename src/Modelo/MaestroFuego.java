package Modelo;

public class MaestroFuego extends MaestroUnElemento implements IMaestroFuego {
    public MaestroFuego(String nombre, String nacion, String genero, int edad, boolean estaVivo, int energia, int nivelDeDominio) {
        super(nombre, nacion, genero, edad, estaVivo, energia, nivelDeDominio);
    }

    @Override
    public void atacar() throws ExcepcionEnergia {
        verificarEnergia();
        this.energia -= 10;
        System.out.println("\n" + nombre + " realiza su ataque:");
        crearAnilloDeFlamas();
        lanzarBolaDeFuego();
        System.out.println("Energía restante: " + this.energia);
    }

    @Override
    public String toFileString() {
        return "MaestroFuego," + nombre + "," + nacion + "," + genero + "," + edad + "," + estaVivo + "," + energia + "," + nivelDeDominioSobreSuElemento;
    }
}