package estacionamento.modelo;

/** Comprovante de uma saída (record = classe imutável só com dados). */
public record Recibo(String placa, long minutos, double valor) {
    @Override
    public String toString() {
        return String.format("Recibo: %s | %d min | R$ %.2f", placa, minutos, valor);
    }
}
