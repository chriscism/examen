package Modelo;

public interface IMaestroTierra {
    public default void controlarTierra() { System.out.println("Concentración para controlar la tierra"); }
    public default void crearMuro() { System.out.println("Levanta una muralla de roca"); }
    public default void aventarRoca() { System.out.println("Lanza una roca gigante"); }
    public default void hacerTerremoto() { System.out.println("Golpea el suelo generando un terremoto"); }
}
