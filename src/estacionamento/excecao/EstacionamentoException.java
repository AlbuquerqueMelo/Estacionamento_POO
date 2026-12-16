package estacionamento.excecao;

/** Única exceção do sistema: carrega a mensagem de erro para o usuário. */
public class EstacionamentoException extends RuntimeException {
    public EstacionamentoException(String mensagem) {
        super(mensagem);
    }
}
