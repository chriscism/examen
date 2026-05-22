package Modelo;

public class MaestroAire extends MaestroUnElemento implements IMaestroAire {
    public MaestroAire(String nombre, String nacion, String genero, int edad, boolean estaVivo, int energia, int nivelDeDominio) {
        super(nombre, nacion, genero, edad, estaVivo, energia, nivelDeDominio);
    }

    @Override
    public void atacar() throws ExcepcionEnergia {
        verificarEnergia();
        this.energia -= 10;
        System.out.println("\n" + nombre + " realiza su ataque:");
        crearRafaga();
        lanzarBolaDeAire();
        System.out.println("Energía restante: " + this.energia);
    }

    @Override
    public String toFileString() {
        return "MaestroAire," + nombre + "," + nacion + "," + genero + "," + edad + "," + estaVivo + "," + energia + "," + nivelDeDominioSobreSuElemento;
    }
}
