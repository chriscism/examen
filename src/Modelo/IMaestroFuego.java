package Modelo;

public interface IMaestroFuego {
    public default void controlarFuego() { System.out.println("Concentración para controlar el fuego"); }

    public default void lanzarBolaDeFuego() {
        System.out.println("Lanza una bola de fuego");
    }

    public default void crearAnilloDeFlamas() { System.out.println("Gira sobre sí mismo creando un muro de fuego expansivo."); }

    public default void lanzarRayo() { System.out.println("Canaliza energía y lanza un rayo"); }
}
