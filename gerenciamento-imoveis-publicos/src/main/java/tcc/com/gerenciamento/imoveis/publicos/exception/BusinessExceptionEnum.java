package tcc.com.gerenciamento.imoveis.publicos.exception;



import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum BusinessExceptionEnum {

    // Erros genéricos e de autenticação
    DESCONHECIDO(100000, "Erro desconhecido no servidor!"),
    USUARIO_OU_SENHA_INVALIDOS(100001, "Email ou senha inválidos"),
    VALIDACAO(100002, "Erro de validação"),
    USUARIO_NAO_ENCONTRADO(100003, "Usuário não encontrado"),
    AS_SENHAS_NAO_COINCIDEM(100004, "As senhas não coincidem"),
    SENHA_ATUAL_INCORRETA(100005, "Senha atual incorreta"),
    USUARIO_JA_EXISTE(100006, "O usuário já existe"),
    EMAIL_JA_EXISTE(100007, "Email já utilizado"),

    // Erros do domínio de imóveis públicos
    IMOVEL_NAO_ENCONTRADO(200001, "Imóvel não encontrado"),
    IMOVEL_JA_CADASTRADO(200002, "Imóvel já cadastrado"),
    RESPONSAVEL_NAO_ENCONTRADO(200003, "Responsável pelo imóvel não encontrado"),

    // Erros de agendamento/ocupação
    AGENDAMENTO_JA_EXISTE(300001, "Agendamento já existe"),
    AGENDAMENTO_NAO_ENCONTRADO(300002, "Agendamento não encontrado"),

    // Erros de sistema
    PERMISSAO_NEGADA(400001, "Permissão negada"),
    TOKEN_INVALIDO(400002, "Token inválido ou expirado");

    private final Integer codigo;
    private final String mensagem;

    public ExceptionResponse getExceptionResponse() {
        return ExceptionResponse.builder()
                .codigo(codigo)
                .mensagem(mensagem)
                .build();
    }
}
