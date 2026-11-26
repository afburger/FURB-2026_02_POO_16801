package provas.prova03.modelo;

import java.io.Serializable;

/** Camada de modelo: só dados e regras, não conhece tela nem arquivo. */
public class Treino implements Serializable { // Serializable só é necessário se usar ObjectOutputStream

    private String descricao;
    private double distanciaKm;
    private double tempoMinutos;

    public Treino(String descricao, double distanciaKm, double tempoMinutos) {
        setDescricao(descricao);
        setDistanciaKm(distanciaKm);   // usa o setter para aproveitar a validação
        setTempoMinutos(tempoMinutos);
    }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public double getDistanciaKm() { return distanciaKm; }
    public void setDistanciaKm(double distanciaKm) {
        if (distanciaKm <= 0) {
            throw new IllegalArgumentException("A distância deve ser maior que zero");
        }
        this.distanciaKm = distanciaKm;
    }

    public double getTempoMinutos() { return tempoMinutos; }
    public void setTempoMinutos(double tempoMinutos) { this.tempoMinutos = tempoMinutos; }

    public double calcularPace() {
        return tempoMinutos / distanciaKm;
    }
}
