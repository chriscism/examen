package Controlador;

import Modelo.*;
import Vista.Vista;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Controlador {
    private Vista vista;
    private List<Personaje> personajes;
    private final String ARCHIVO = "personajes.txt";

    public Controlador(Vista vista) {
        this.vista = vista;
        this.personajes = new ArrayList<>();
        cargarDatos();
    }

    public void iniciar() {
        boolean ejecutando = true;
        while (ejecutando) {
            try {
                int opcion = vista.mostrarMenuPrincipal();
                switch (opcion) {
                    case 1:
                        crearPersonaje();
                        break;
                    case 2:
                        atacar();
                        break;
                    case 3:
                        guardarDatos();
                        ejecutando = false;
                        break;
                    default:
                        vista.mostrarError("Opción no válida.");
                }
            } catch (Exception e) {
                vista.mostrarError("Entrada inválida.");
            }
        }
    }

    private void crearPersonaje() {
        String tipo = vista.pedirTipoPersonaje();
        String nombre = vista.pedirTexto("Nombre del personaje");
        String nacion = vista.pedirTexto("Nación (ej. Nación del Fuego, Reino Tierra)");
        String genero = vista.pedirTexto("Género");
        int edad = vista.pedirEntero("Edad");
        boolean estaVivo = vista.pedirBooleano("¿Está vivo?");
        int energia = vista.pedirEntero("Energía inicial");
        if (tipo.equals("M")) {
            int nivelDominio = vista.pedirEntero("Nivel de dominio del elemento (1 al 10)");
            int elemento = vista.pedirElemento();

            switch (elemento) {
                case 1:
                    personajes.add(new MaestroAgua(nombre, nacion, genero, edad, estaVivo, energia, nivelDominio));
                    break;
                case 2:
                    personajes.add(new MaestroTierra(nombre, nacion, genero, edad, estaVivo, energia, nivelDominio));
                    break;
                case 3:
                    personajes.add(new MaestroFuego(nombre, nacion, genero, edad, estaVivo, energia, nivelDominio));
                    break;
                case 4:
                    personajes.add(new MaestroAire(nombre, nacion, genero, edad, estaVivo, energia, nivelDominio));
                    break;
                default:
                    vista.mostrarError("Elemento no válido.");
                    return;
            }
            vista.mostrarMensaje("Maestro creado exitosamente.");

        } else if (tipo.equals("G")) {
            String arma = vista.pedirTexto("Habilidad o Arma principal");
            personajes.add(new Guerrero(nombre, nacion, genero, edad, estaVivo, energia, arma));
            vista.mostrarMensaje("Guerrero creado exitosamente.");

        } else if (tipo.equals("A")) {
            personajes.add(new Aang(nombre, nacion, genero, edad, estaVivo, energia));
            vista.mostrarMensaje("Avatar creado exitosamente.");

        } else {
            vista.mostrarError("Letra desconocida.");
        }
    }

    private void atacar() {
        if (personajes.isEmpty()) {
            vista.mostrarMensaje("No hay personajes en el equipo. Crea uno primero.");
            return;
        }

        vista.mostrarMensaje("¿Qué personaje quieres que ataque?");
        for (int i = 0; i < personajes.size(); i++) {
            Personaje p = personajes.get(i);
            vista.mostrarMensaje((i + 1) + ". " + p.getNombre() + " (Energía: " + p.getEnergia() + ")");
        }

        int indice = vista.pedirEntero("Elige el número del personaje") - 1;

        if (indice < 0 || indice >= personajes.size()) {
            vista.mostrarError("Número de personaje inválido.");
            return;
        }

        Personaje p = personajes.get(indice);

        if (p instanceof MaestroUnElemento) {
            try {
                vista.mostrarMensaje(p.getNombre() + " se prepara para atacar...");
                ((MaestroUnElemento) p).atacar();
            } catch (ExcepcionEnergia e) {
                vista.mostrarError(e.getMessage());
            }
        } else if (p instanceof Aang) {
            try {
                ((Aang) p).atacar();
            } catch (ExcepcionEnergia e) {
                vista.mostrarError(e.getMessage());
            }
        } else if (p instanceof Guerrero) {
            try {
                ((Guerrero) p).atacar();
            } catch (ExcepcionEnergia e) {
                vista.mostrarError(e.getMessage());
            }
        }
    }




    private void guardarDatos() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARCHIVO))) {
            for (Personaje p : personajes) {
                bw.write(p.toFileString());
                bw.newLine();
            }
            vista.mostrarMensaje("Datos guardados en " + ARCHIVO + ".");
        } catch (IOException e) {
            vista.mostrarError("No se pudo guardar: " + e.getMessage());
        }
    }

    private void cargarDatos() {
        File file = new File(ARCHIVO);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                try {
                    anadirPersonaje(linea);
                } catch (ExcepcionEnergia e) {
                    vista.mostrarError(e.getMessage() + "Se saltará el registro");
                }
            }
            vista.mostrarMensaje("Datos cargados exitosamente");
        } catch (IOException e) {
            vista.mostrarError("Error al leer el archivo: " + e.getMessage());
        }
    }

    private void anadirPersonaje(String linea) throws ExcepcionEnergia {
        String[] datos = linea.split(",");
        String clase = datos[0];
        String nombre = datos[1];
        String nacion = datos[2];
        String genero = datos[3];
        int edad = Integer.parseInt(datos[4]);
        boolean estaVivo = Boolean.parseBoolean(datos[5]);
        int energia = Integer.parseInt(datos[6]);

        if (energia < 0) {
            throw new ExcepcionEnergia("Energía negativa (" + energia + ") en: " + nombre);
        }
        if (clase.equals("MaestroAgua")) {
            personajes.add(new MaestroAgua(nombre, nacion, genero, edad, estaVivo, energia, Integer.parseInt(datos[7])));
        } else if (clase.equals("MaestroTierra")) {
            personajes.add(new MaestroTierra(nombre, nacion, genero, edad, estaVivo, energia, Integer.parseInt(datos[7])));
        } else if (clase.equals("MaestroFuego")) {
            personajes.add(new MaestroFuego(nombre, nacion, genero, edad, estaVivo, energia, Integer.parseInt(datos[7])));
        } else if (clase.equals("MaestroAire")) {
            personajes.add(new MaestroAire(nombre, nacion, genero, edad, estaVivo, energia, Integer.parseInt(datos[7])));
        } else if (clase.equals("Katara")) {
            personajes.add(new MaestroAgua(nombre, nacion, genero, edad, estaVivo, energia, Integer.parseInt(datos[7])));
        } else if (clase.equals("Guerrero")) {
            personajes.add(new Guerrero(nombre, nacion, genero, edad, estaVivo, energia, datos[7]));
        } else if (clase.equals("Aang")) {
            personajes.add(new Aang(nombre, nacion, genero, edad, estaVivo, energia));
        }
    }
}
