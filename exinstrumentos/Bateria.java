package exinstrumentos;

public class Bateria extends InstrumentoMusical {
    /* Classes que sobrescreve a tocar e afinar da classe
    InstrumentoMusical.java para "tocar e afinar" a bateria */
    @Override
    public void tocar() {
        System.out.println("Batendo os tambores da bateria...");
    }

    @Override
    public void afinar() {
        System.out.println("Afinado os tambores da bateria...");
        System.out.println("Afinado os pratos da bateria...");
        System.out.println("Afinado o bumbo da bateria...\n");
    }
}