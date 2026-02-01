package tcc.com.gerenciamento.imoveis.publicos.exception;

import lombok.Builder;
import lombok.Data;

// A classe representa a resposta de exceção que será enviada ao cliente.
@Data // Gera automaticamente os métodos getters, setters, equals(), hashCode() e toString()
@Builder // Gera um padrão Builder para criar objetos dessa classe de maneira mais legível
public class ExceptionResponse {

    // Atributo que armazena o código do erro
    private Integer codigo;

    // Atributo que armazena a mensagem do erro
    private String mensagem;

    // Atributo opcional que armazena a causa do erro, caso exista
    private String causa;
}
