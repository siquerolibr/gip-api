// Pacote onde a classe está localizada.
package tcc.com.gerenciamento.imoveis.publicos.exception;

// Importação das anotações do Lombok.
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

// Lombok: Gera automaticamente os métodos getters para os atributos da classe.
@Getter
@Builder
// Lombok: Gera um construtor que inclui apenas os campos finais (final).
@RequiredArgsConstructor
public class BusinessException extends RuntimeException {

    // Código do erro, representando um identificador específico para a exceção.
    private final Integer codigo;

    // Construtor que recebe uma enumeração de erros de negócio (BusinessExceptionEnum).
    // Ele utiliza a mensagem e o código associados à enumeração.
    public BusinessException(BusinessExceptionEnum businessExceptionEnum) {
        super((businessExceptionEnum.getMensagem()));
        // Inicializa o código do erro com o código fornecido na enumeração.
        codigo = businessExceptionEnum.getCodigo();
    }

    // Método que cria uma resposta padronizada para exceções de negócio.
    public ExceptionResponse getExceptionResponse() {
        // Utiliza o Builder do Lombok para construir uma instância de ExceptionResponse.
        return ExceptionResponse.builder()
                .codigo(codigo) // Inclui o código do erro.
                .mensagem(getMessage()) // Recupera a mensagem da exceção.
                .build(); // Constrói e retorna o objeto ExceptionResponse.
    }

}
