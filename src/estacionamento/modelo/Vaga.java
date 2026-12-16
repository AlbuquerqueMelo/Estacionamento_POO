package estacionamento.modelo;

import java.time.LocalDateTime;

public class Vaga {
    private final int numero;
    private Veiculo veiculo;          // null = vaga livre
    private LocalDateTime entrada;

    public Vaga(int numero) {
        this.numero = numero;
    }

    public int getNumero() { return numero; }
    public Veiculo getVeiculo() { return veiculo; }
    public LocalDateTime getEntrada() { return entrada; }
    public boolean isLivre() { return veiculo == null; }

    public void ocupar(Veiculo veiculo) {
        this.veiculo = veiculo;
        this.entrada = LocalDateTime.now();
    }

    public void liberar() {
        this.veiculo = null;
        this.entrada = null;
    }

    @Override
    public String toString() {
        return "Vaga " + numero + ": " + (isLivre() ? "livre" : veiculo);
    }
}
