import Modelo.*;
import Controlador.Controlador;
import Vista.Vista;

void main() {
    Vista vista = new Vista();
    Controlador controlador = new Controlador(vista);
    controlador.iniciar();
}
