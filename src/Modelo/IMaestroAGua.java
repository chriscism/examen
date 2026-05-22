package Modelo;

public interface IMaestroAGua {
    public default void controlAgua() {
        System.out.println("Concentración para controlar el agua");
    }

    public default void lanzarBolaAgua() { System.out.println("Lanza bola de agua"); }

    public default void congelarAgua() { System.out.println("Ha congelado el agua"); }

    public  default void congelarPersona() { System.out.println("Atrapa a su oponente en una prisión de hielo"); }
}
