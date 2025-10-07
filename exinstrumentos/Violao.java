package exinstrumentos;

public class Violao extends InstrumentoMusical {
    /* Classes que sobrescreve a tocar e afinar da classe
    InstrumentoMusical.java para "tocar e afinar" o violao */
    @Override
    public void tocar() {
        System.out.println("Soando as cordas do violão... ");
    }

    @Override
    public void afinar(){
        System.out.println("Afinando as cordas do violão... ");
    }
}