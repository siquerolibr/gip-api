package tcc.com.gerenciamento.imoveis.publicos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class GerenciamentoImoveisPublicosApplication {

	public static void main(String[] args) {
		SpringApplication.run(GerenciamentoImoveisPublicosApplication.class, args);
	}

}
