package tcc.com.gerenciamento.imoveis.publicos.utils;

import java.io.IOException;
import java.nio.file.*;
import java.util.Base64;
import java.util.UUID;

public class ArquivoUtils {

    private static final String NOME_PASTA = "ArquivosGerenciadosImoveisPublicos";
    private static final Path PASTA_DOCUMENTOS = Paths.get(
            System.getProperty("user.home"),
            pegarNomePastaDocumentos(),
            NOME_PASTA
    );

    static {
        try {
            Files.createDirectories(PASTA_DOCUMENTOS);
        } catch (IOException e) {
            throw new RuntimeException("Não foi possível criar a pasta de arquivos gerenciados.", e);
        }
    }

    private static String pegarNomePastaDocumentos() {
        if (System.getProperty("os.name").toLowerCase().contains("win")) {
            return "Documents";
        } else {
            return "Documentos";
        }
    }


    public static String salvarArquivo(String dataUri, String nomeOriginal) throws IOException {
        String base64;
        int commaIndex = dataUri.indexOf(',');
        if (commaIndex >= 0) {
            base64 = dataUri.substring(commaIndex + 1);
        } else {
            base64 = dataUri;
        }
        String nomeArquivo = UUID.randomUUID() +  "_" + nomeOriginal;
        Path caminhoArquivo = PASTA_DOCUMENTOS.resolve(nomeArquivo);
        byte[] bytes = Base64.getDecoder().decode(base64);
        Files.write(caminhoArquivo, bytes, StandardOpenOption.CREATE_NEW);
        return caminhoArquivo.toString();
    }

    public static String pegarArquivo(String caminho) throws IOException {
        Path path = Paths.get(caminho);
        if (!Files.exists(path)) {
            throw new IOException("Arquivo não encontrado: " + caminho);
        }
        return Base64.getEncoder().encodeToString(Files.readAllBytes(path));
    }

    public static boolean deletarArquivo(String caminho) throws IOException {
        Path path = Paths.get(caminho);
        return Files.deleteIfExists(path);
    }
}