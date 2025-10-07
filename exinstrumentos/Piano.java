package exinstrumentos;

public class Piano extends InstrumentoMusical {
    /* Classes que sobrescreve a tocar e afinar da classe
    InstrumentoMusical.java para "tocar e afinar" o piano */
    @Override
    public void tocar() {
        System.out.println("Pressionando as teclas do piano...");
    }

    @Override
    public void afinar() {
        System.out.println("Afinando as teclas do piano...");
    }
}