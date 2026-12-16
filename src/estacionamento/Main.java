package estacionamento;

import estacionamento.excecao.EstacionamentoException;
import estacionamento.modelo.*;

import java.util.Scanner;

/** Interface de console. */
public class Main {
    private static final Scanner in = new Scanner(System.in);
    private static final Estacionamento est = new Estacionamento(10);

    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println("""

                    === ESTACIONAMENTO ===
                    1 - Cadastrar veículo
                    2 - Listar veículos
                    3 - Editar veículo
                    4 - Excluir veículo
                    5 - Registrar entrada
                    6 - Registrar saída
                    7 - Relatórios
                    0 - Sair""");
            opcao = lerNumero("Opção: ");
            try {
                executar(opcao);
            } catch (EstacionamentoException e) {
                System.out.println("Erro: " + e.getMessage());
            } catch (NumberFormatException e) {
               System.out.println("Erro: digite apenas números.");
            }
        } while (opcao != 0);
    }

    private static void executar(int opcao) {
        switch (opcao) {
            case 1 -> {
                int tipo = lerNumero("Tipo (1-Carro 2-Moto): ");
                String placa = ler("Placa: ");
                String modelo = ler("Modelo: ");
                String dono = ler("Proprietário: ");
                est.cadastrar(tipo == 2 ? new Moto(placa, modelo, dono) : new Carro(placa, modelo, dono));
                System.out.println("Veículo cadastrado!");
            }
            case 2 -> est.listar().forEach(System.out::println);
            case 3 -> {
                Veiculo v = est.buscar(ler("Placa: "));
                v.setModelo(ler("Novo modelo: "));
                v.setProprietario(ler("Novo proprietário: "));
                System.out.println("Atualizado: " + v);
            }
            case 4 -> {
                est.excluir(ler("Placa: "));
                System.out.println("Veículo excluído.");
            }
            case 5 -> System.out.println("Entrada na " + est.registrarEntrada(ler("Placa: ")));
            case 6 -> {
                String placa = ler("Placa: ");
                String simulado = ler("Minutos de permanência (Enter = tempo real): ");
                Long minutos = simulado.isBlank() ? null : Long.parseLong(simulado.trim());
                System.out.println(est.registrarSaida(placa, minutos));
            }
            case 7 -> {
                est.getVagas().forEach(System.out::println);
                System.out.println("--- Saídas ---");
                est.getRecibos().forEach(System.out::println);
                System.out.printf("Faturamento total: R$ %.2f%n", est.faturamentoTotal());
            }
            case 0 -> System.out.println("Até logo!");
            default -> System.out.println("Opção inválida.");
        }
    }

    private static String ler(String texto) {
        System.out.print(texto);
        return in.nextLine();
    }

    private static int lerNumero(String texto) {
        try {
            return Integer.parseInt(ler(texto).trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
