package provas.prova03.persistencia;

import java.io.*;

import provas.prova03.modelo.Treino;

/** Alternativa (versão ARQUIVO BINÁRIO) com DataOutputStream/DataInputStream. Mesma interface pública. */
public class TreinoArquivoBinario {

    private String nomeArquivo;

    public TreinoArquivoBinario(String nomeArquivo) {
        this.nomeArquivo = nomeArquivo;
    }

    public void salvar(Treino treino) throws IOException {
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(new File(nomeArquivo)))) {
            dos.writeUTF(treino.getDescricao());
            dos.writeDouble(treino.getDistanciaKm());
            dos.writeDouble(treino.getTempoMinutos());
        }
    }

    public Treino carregar() throws IOException {
        try (DataInputStream dis = new DataInputStream(new FileInputStream(new File(nomeArquivo)))) {
            String descricao = dis.readUTF();          // mesma ordem da gravação
            double distanciaKm = dis.readDouble();
            double tempoMinutos = dis.readDouble();
            return new Treino(descricao, distanciaKm, tempoMinutos);
        }
    }
}
