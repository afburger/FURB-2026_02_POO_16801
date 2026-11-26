package provas.prova03.ui;

import java.awt.BorderLayout;
import javax.swing.*;

import provas.prova03.modelo.Treino;
import provas.prova03.persistencia.TreinoArquivo;

/**
 * Camada de interface gráfica: lê/escreve os campos e delega para modelo e
 * persistência.
 */
public class TreinoUi extends JFrame {

    private JTextField txtDescricao = new JTextField(20);
    private JTextField txtDistancia = new JTextField(8);
    private JTextField txtTempo = new JTextField(8);
    private JButton btnSalvar = new JButton("Salvar");
    private JButton btnCarregar = new JButton("Carregar");
    private JButton btnPace = new JButton("Calcular pace");
    private JLabel lblMensagem = new JLabel(" ");
    private TreinoArquivo arquivo = new TreinoArquivo("treino.txt");

    public static void main(String[] args) {
        new TreinoUi().setVisible(true);
    }

    public TreinoUi() {
        super("Meu Treino");
        setLayout(new BorderLayout(5, 5));

        // Campos: três linhas empilhadas em NORTH, CENTER e SOUTH
        JPanel pnlCampos = new JPanel(new BorderLayout(5, 5));
        pnlCampos.add(criarLinha("Descrição:", txtDescricao), BorderLayout.NORTH);
        pnlCampos.add(criarLinha("Distância (km):", txtDistancia), BorderLayout.CENTER);
        pnlCampos.add(criarLinha("Tempo (min):", txtTempo), BorderLayout.SOUTH);

        // Botões: um em cada região WEST, CENTER e EAST
        JPanel pnlBotoes = new JPanel(new BorderLayout(5, 5));
        pnlBotoes.add(btnSalvar, BorderLayout.WEST);
        pnlBotoes.add(btnCarregar, BorderLayout.CENTER);
        pnlBotoes.add(btnPace, BorderLayout.EAST);

        add(pnlCampos, BorderLayout.NORTH);
        add(pnlBotoes, BorderLayout.CENTER);
        add(lblMensagem, BorderLayout.SOUTH);

        btnSalvar.addActionListener(e -> salvar());
        btnCarregar.addActionListener(e -> carregar());
        btnPace.addActionListener(e -> calcularPace());

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
    }

    /**
     * Monta uma linha do formulário: rótulo à esquerda (WEST) e campo ocupando o
     * resto (CENTER).
     */
    private JPanel criarLinha(String rotulo, JTextField campo) {
        JPanel linha = new JPanel(new BorderLayout(5, 5));
        linha.add(new JLabel(rotulo), BorderLayout.WEST);
        linha.add(campo, BorderLayout.CENTER);
        return linha;
    }

    private Treino lerCampos() {
        String descricao = txtDescricao.getText();
        double distanciaKm = Double.parseDouble(txtDistancia.getText());
        double tempoMinutos = Double.parseDouble(txtTempo.getText());
        return new Treino(descricao, distanciaKm, tempoMinutos);
    }

    private void salvar() {
        try {
            arquivo.salvar(lerCampos());
            lblMensagem.setText("Treino salvo!");
        } catch (NumberFormatException e) {
            lblMensagem.setText("Erro: informe números válidos (use ponto)");
        } catch (Exception e) {
            lblMensagem.setText("Erro: " + e.getMessage());
        }
    }

    private void carregar() {
        try {
            Treino treino = arquivo.carregar();
            txtDescricao.setText(treino.getDescricao());
            txtDistancia.setText(String.valueOf(treino.getDistanciaKm()));
            txtTempo.setText(String.valueOf(treino.getTempoMinutos()));
            lblMensagem.setText("Treino carregado!");
        } catch (Exception e) {
            lblMensagem.setText("Erro: " + e.getMessage());
        }
    }

    private void calcularPace() {
        try {
            Treino treino = lerCampos();
            lblMensagem.setText(String.format("Pace: %.2f min/km", treino.calcularPace()));
        } catch (NumberFormatException e) {
            lblMensagem.setText("Erro: informe números válidos (use ponto)");
        } catch (IllegalArgumentException e) {
            lblMensagem.setText("Erro: " + e.getMessage());
        }
    }

}
