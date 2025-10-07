package exinstrumentos;

import java.util.ArrayList;
import java.util.List;

public class Orquestra {
    /* Arquivo que define toda a Orquestra chamando
    as funções afinar e tocar de cada instrumento */
    private List<InstrumentoMusical> instrumentos = new ArrayList<>();

    public void adicionarInstrumento(InstrumentoMusical instrumento) {
        this.instrumentos.add(instrumento);
    }

    public void apresentar() {
        System.out.println("--- Os intrumentos estao sendo AFINADOS--- ");
        for (InstrumentoMusical instrumento : instrumentos) {
            instrumento.afinar();
        }

        System.out.println("--- A orquestra vai começar a apresentação! ---");
        for (InstrumentoMusical instrumento : instrumentos) {
            instrumento.tocar();
        }
    }
}