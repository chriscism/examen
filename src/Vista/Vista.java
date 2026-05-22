package Vista;

import java.util.Scanner;

public class Vista {
    private Scanner scanner = new Scanner(System.in);

    public int mostrarMenuPrincipal() {
        System.out.println("AVATAR, LA LEYENDA DE AANG");
        System.out.println("1. Crear Personaje");
        System.out.println("2. Hacer que un personaje ataque");
        System.out.println("3. Guardar y Salir");
        System.out.print("Elige una opción: ");
        return Integer.parseInt(scanner.nextLine());
    }

    public String pedirTipoPersonaje() {
        System.out.print("¿Tu personaje es (M)aestro, (G)uerrero o (A)vatar?: ");
        return scanner.nextLine().toUpperCase();
    }

    public String pedirTexto(String mensaje) {
        System.out.print(mensaje + ": ");
        return scanner.nextLine();
    }

    public int pedirEntero(String mensaje) {
        System.out.print(mensaje + ": ");
        return Integer.parseInt(scanner.nextLine());
    }

    public boolean pedirBooleano(String mensaje) {
        System.out.print(mensaje + " (S/N): ");
        return scanner.nextLine().trim().equalsIgnoreCase("S");
    }

    public int pedirElemento() {
        System.out.println("¿Qué elemento controla?");
        System.out.println("1. Agua | 2. Tierra | 3. Fuego | 4. Aire");
        System.out.print("Elige un número: ");
        return Integer.parseInt(scanner.nextLine());
    }
    public void mostrarMensaje(String mensaje) { System.out.println("-> " + mensaje); }
    public void mostrarError(String error) { System.err.println("-> ERROR: " + error); }
}
