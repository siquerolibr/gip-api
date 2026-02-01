package tcc.com.gerenciamento.imoveis.publicos.exception;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
@RequiredArgsConstructor
public class ExceptionHandlerImp {

    @ResponseStatus(code = HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ExceptionResponse handler(MethodArgumentNotValidException exception, HttpServletRequest request) {
        log.error(exception.getMessage(), exception);
        String mensagem = BusinessExceptionEnum.VALIDACAO.getMensagem() + exception.getBindingResult().getFieldErrors().get(0).getDefaultMessage();
        return ExceptionResponse.builder()
                .codigo(BusinessExceptionEnum.VALIDACAO.getCodigo())
                .mensagem(mensagem)
                .build();
    }

    @ResponseStatus(code = HttpStatus.BAD_REQUEST)
    @ExceptionHandler(BusinessException.class)
    public ExceptionResponse handler(BusinessException exception, HttpServletRequest request) {
        log.error(exception.getMessage(), exception);
        return exception.getExceptionResponse();
    }

    @ResponseStatus(code = HttpStatus.BAD_REQUEST)
    @ExceptionHandler(Exception.class)
    public ExceptionResponse handler(Exception exception) {
        log.error(exception.getMessage(), exception);
        ExceptionResponse exceptionResponse = BusinessExceptionEnum.DESCONHECIDO.getExceptionResponse();
        exceptionResponse.setCausa(exception.getMessage());
        return exceptionResponse;
    }
}