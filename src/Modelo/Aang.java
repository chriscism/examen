package Modelo;

public class Aang extends  Personaje implements  IMaestroAGua, IMaestroTierra, IMaestroAire, IMaestroFuego{
    public Aang(int energy){
        super("Aang", "Nómadas del Aire", "M", 112, true, energy);
    }

    public Aang(String nombre, String nacion, String genero, int edad, boolean estaVivo, int energia) {
        super(nombre, nacion, genero, edad, estaVivo, energia);
    }

    public void atacar() throws ExcepcionEnergia {
        if (this.energia < 10) {
            throw new ExcepcionEnergia("Energía insuficiente.");
        }
        this.energia -= 10;
        System.out.println("\n" + nombre + " convoca los 4 elementos.");
        controlarAire();
        controlAgua();
        controlarTierra();
        controlarFuego();
        System.out.println("Energía restante: " + this.energia);
    }

    public String toFileString() {
        return "Aang," + nombre + "," + nacion + "," + genero + "," + edad + "," + estaVivo + "," + energia;
    }

}
