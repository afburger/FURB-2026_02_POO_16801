package provas.prova03.persistencia;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

import provas.prova03.modelo.Treino;

/** Camada de persistência (versão ARQUIVO TEXTO): um dado por linha. Não usa nada de Swing. */
public class TreinoArquivo {

    private String nomeArquivo;

    public TreinoArquivo(String nomeArquivo) {
        this.nomeArquivo = nomeArquivo;
    }

    public void salvar(Treino treino) throws FileNotFoundException {
        try (PrintWriter out = new PrintWriter(new File(nomeArquivo))) {
            out.println(treino.getDescricao());
            out.println(treino.getDistanciaKm());
            out.println(treino.getTempoMinutos());
        }
    }

    public Treino carregar() throws FileNotFoundException {
        try (Scanner sc = new Scanner(new File(nomeArquivo))) {
            String descricao = sc.nextLine();
            // nextLine + parseDouble evita o problema do Locale (nextDouble espera vírgula em pt-BR)
            double distanciaKm = Double.parseDouble(sc.nextLine());
            double tempoMinutos = Double.parseDouble(sc.nextLine());
            return new Treino(descricao, distanciaKm, tempoMinutos);
        }
    }
}
