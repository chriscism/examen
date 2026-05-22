package Modelo;

public abstract class MaestroUnElemento extends Personaje {
    // va del 1 al 10
    protected int nivelDeDominioSobreSuElemento;

    public MaestroUnElemento(String nombre, String nacion, String genero, int edad, boolean estaVivo, int energia, int nivelDeDominioSobreSuElemento){
        super(nombre, nacion, genero, edad, estaVivo, energia);
        this.nivelDeDominioSobreSuElemento = nivelDeDominioSobreSuElemento;
    }

    public MaestroUnElemento(int nivelDeDominioSobreSuElemento){
        this.nivelDeDominioSobreSuElemento = nivelDeDominioSobreSuElemento;
    }

    public int getNivelDeDominioSobreSuElemento(){
        return this.nivelDeDominioSobreSuElemento;
    }

    public void setNivelDeDominioSobreSuElemento(int nivelDeDominioSobreSuElemento){
        this.nivelDeDominioSobreSuElemento = nivelDeDominioSobreSuElemento;
    }

    public void incrementarNivelDeDominio(){
        if(nivelDeDominioSobreSuElemento < 10) {
            nivelDeDominioSobreSuElemento++;
        }
    }

    public abstract void atacar() throws ExcepcionEnergia;

    protected void verificarEnergia() throws ExcepcionEnergia {
        if (this.energia < 10) {
            throw new ExcepcionEnergia("Energía insuficiente");
        }
    }
}
