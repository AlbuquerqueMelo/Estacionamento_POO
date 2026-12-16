package estacionamento.modelo;

import estacionamento.excecao.EstacionamentoException;

public abstract class Veiculo implements Tarifavel {
    private final String placa;
    private String modelo;
    private String proprietario;

    public Veiculo(String placa, String modelo, String proprietario) {
        // aceita placa antiga (ABC1234) e Mercosul (ABC1D23)
        if (placa == null || !placa.trim().toUpperCase().matches("[A-Z]{3}[0-9][A-Z0-9][0-9]{2}")) {
            throw new EstacionamentoException("Placa inválida (use ABC1234 ou ABC1D23).");
        }
        this.placa = placa.trim().toUpperCase();
        setModelo(modelo);
        setProprietario(proprietario);
    }

    public abstract String getTipo();

    public String getPlaca() { return placa; }
    public String getModelo() { return modelo; }
    public String getProprietario() { return proprietario; }

    public void setModelo(String modelo) {
        if (modelo == null || modelo.isBlank()) throw new EstacionamentoException("O modelo não pode ser vazio.");
        this.modelo = modelo.trim();
    }

    public void setProprietario(String proprietario) {
        if (proprietario == null || proprietario.isBlank()) throw new EstacionamentoException("O proprietário não pode ser vazio.");
        this.proprietario = proprietario.trim();
    }

    @Override
    public String toString() {
        return getTipo() + " " + placa + " - " + modelo + " (" + proprietario + ")";
    }
}
