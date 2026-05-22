package Modelo;

public class MaestroTierra extends MaestroUnElemento implements IMaestroTierra {
    public MaestroTierra(String nombre, String nacion, String genero, int edad, boolean estaVivo, int energia, int nivelDeDominio) {
        super(nombre, nacion, genero, edad, estaVivo, energia, nivelDeDominio);
    }

    @Override
    public void atacar() throws ExcepcionEnergia {
        verificarEnergia();
        this.energia -= 10;
        System.out.println("\n" + nombre + " realiza su ataque:");
        hacerTerremoto();
        aventarRoca();
        System.out.println("Energía restante: " + this.energia);
    }

    @Override
    public String toFileString() {
        return "MaestroTierra," + nombre + "," + nacion + "," + genero + "," + edad + "," + estaVivo + "," + energia + "," + nivelDeDominioSobreSuElemento;
    }
}