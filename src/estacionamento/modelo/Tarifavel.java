package estacionamento.modelo;

/** Tudo que paga tarifa no estacionamento. */
public interface Tarifavel {

    double getFator();

    /** R$ 5,00 por hora iniciada (x fator do veículo). Até 15 minutos é grátis. */
    default double calcularTarifa(long minutos) {
        if (minutos <= 15) {
            return 0;
        }
        return Math.ceil(minutos / 60.0) * 5.0 * getFator();
    }
}
