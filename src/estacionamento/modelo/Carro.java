package estacionamento.modelo;

public class Carro extends Veiculo {
    public Carro(String placa, String modelo, String proprietario) {
        super(placa, modelo, proprietario);
    }

    @Override
    public String getTipo() { return "Carro"; }

    @Override
    public double getFator() { return 1.0; }
}
