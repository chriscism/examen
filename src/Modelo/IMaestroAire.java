package Modelo;

public interface IMaestroAire {
    public default void controlarAire() { System.out.println("Concentración para controlar el aire"); }
    public default void crearRafaga() { System.out.println("Ha generado un huracán"); }
    public default void levitar() { System.out.println("Se ha elevado en el aire"); }
    public default void lanzarBolaDeAire() { System.out.println("Dispara una esfera de aire comprimido"); }

}
