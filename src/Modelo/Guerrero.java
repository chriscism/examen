package Modelo;

public class Guerrero extends Personaje{
    private String habilidad;

    public Guerrero(String nombre, String nacion, String genero, int edad, boolean estaVivo, int energia, String habilidad) {
        super(nombre, nacion, genero, edad, estaVivo, energia);
        this.habilidad = habilidad;
    }

    @Override
    public String toFileString() {
        return "Guerrero," + nombre + "," + nacion + "," + genero + "," + edad + "," + estaVivo + "," + energia + "," + habilidad;
    }

    public void atacar() throws ExcepcionEnergia {
        if (this.energia < 10) {
            throw new ExcepcionEnergia("Energía insuficiente.");
        }
        this.energia -= 10;

        System.out.println("\n" + nombre + " ataca");
        System.out.println("Usó su " + this.habilidad);
        System.out.println("Energía restante de " + nombre + ": " + this.energia);
    }
}
