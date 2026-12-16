package estacionamento;

import estacionamento.excecao.EstacionamentoException;
import estacionamento.modelo.*;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;

/** Regras do estacionamento: veículos cadastrados, vagas e recibos. */
public class Estacionamento {
    private final Map<String, Veiculo> veiculos = new HashMap<>();   // chave: placa
    private final List<Vaga> vagas = new ArrayList<>();
    private final List<Recibo> recibos = new ArrayList<>();

    public Estacionamento(int quantidadeVagas) {
        for (int i = 1; i <= quantidadeVagas; i++) {
            vagas.add(new Vaga(i));
        }
    }

    // ---------- Veículos (cadastro, consulta, edição, exclusão) ----------

    public void cadastrar(Veiculo v) {
        if (veiculos.containsKey(v.getPlaca())) {
            throw new EstacionamentoException("Já existe um veículo com a placa " + v.getPlaca());
        }
        veiculos.put(v.getPlaca(), v);
    }

    public Veiculo buscar(String placa) {
        Veiculo v = veiculos.get(placa.trim().toUpperCase());
        if (v == null) {
            throw new EstacionamentoException("Veículo não encontrado: " + placa);
        }
        return v;
    }

    public Collection<Veiculo> listar() {
        return veiculos.values();
    }

    public void excluir(String placa) {
        Veiculo v = buscar(placa);
        if (vagaDo(v) != null) {
            throw new EstacionamentoException("O veículo está estacionado. Registre a saída primeiro.");
        }
        veiculos.remove(v.getPlaca());
    }

    // ---------- Entrada e saída ----------

    public Vaga registrarEntrada(String placa) {
        Veiculo v = buscar(placa);
        if (vagaDo(v) != null) {
            throw new EstacionamentoException("O veículo já está estacionado.");
        }
        for (Vaga vaga : vagas) {
            if (vaga.isLivre()) {
                vaga.ocupar(v);
                return vaga;
            }
        }
        throw new EstacionamentoException("Estacionamento lotado!");
    }

    /** Se minutosSimulados for null, usa o tempo real desde a entrada. */
    public Recibo registrarSaida(String placa, Long minutosSimulados) {
        Veiculo v = buscar(placa);
        Vaga vaga = vagaDo(v);
        if (vaga == null) {
            throw new EstacionamentoException("O veículo não está estacionado.");
        }
        long minutos = (minutosSimulados != null)
                ? minutosSimulados
                : Duration.between(vaga.getEntrada(), LocalDateTime.now()).toMinutes();

        Recibo recibo = new Recibo(v.getPlaca(), minutos, v.calcularTarifa(minutos));
        vaga.liberar();
        recibos.add(recibo);
        return recibo;
    }

    private Vaga vagaDo(Veiculo v) {
        for (Vaga vaga : vagas) {
            if (vaga.getVeiculo() == v) return vaga;
        }
        return null;
    }

    // ---------- Relatórios ----------

    public List<Vaga> getVagas() { return vagas; }

    public List<Recibo> getRecibos() { return recibos; }

    public double faturamentoTotal() {
        double total = 0;
        for (Recibo r : recibos) total += r.valor();
        return total;
    }
}
