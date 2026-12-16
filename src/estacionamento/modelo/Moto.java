package estacionamento.modelo;

public class Moto extends Veiculo {
    public Moto(String placa, String modelo, String proprietario) {
        super(placa, modelo, proprietario);
    }

    @Override
    public String getTipo() { return "Moto"; }

    @Override
    public double getFator() { return 0.5; }
}
