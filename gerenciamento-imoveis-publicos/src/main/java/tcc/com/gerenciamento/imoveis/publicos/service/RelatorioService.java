package tcc.com.gerenciamento.imoveis.publicos.service;

import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

import jakarta.annotation.PostConstruct;

import org.springframework.stereotype.Service;

import java.awt.Color;

import lombok.RequiredArgsConstructor;
import tcc.com.gerenciamento.imoveis.publicos.model.Ativo;
import tcc.com.gerenciamento.imoveis.publicos.model.Imovel;
import tcc.com.gerenciamento.imoveis.publicos.model.Manutencao;
import tcc.com.gerenciamento.imoveis.publicos.model.SetorPublico;
import tcc.com.gerenciamento.imoveis.publicos.repository.AtivoRepository;
import tcc.com.gerenciamento.imoveis.publicos.repository.ImovelRepository;
import tcc.com.gerenciamento.imoveis.publicos.repository.ManutencaoRepository;
import tcc.com.gerenciamento.imoveis.publicos.repository.SetorPublicoRepository;

import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Base64;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class RelatorioService {

    private final ManutencaoRepository manutencaoRepository;
    private final ImovelRepository imovelRepository;
    private final SetorPublicoRepository setorPublicoRepository;
    private final AtivoRepository ativoRepository;

    public String gerarRelatorioGastos(Long idImovel, Long idSetorPublico) {
        Document document = new Document(PageSize.A4);
        ByteArrayOutputStream baos = new ByteArrayOutputStream();

        try {
            PdfWriter.getInstance(document, baos);
            document.open();

            String tituloRelatorio = "Relatório de Gastos";
            String subtitulo = "";
            List<Manutencao> manutencoes;

            if (idImovel != null) {
                Imovel imovel = imovelRepository.findById(idImovel)
                        .orElseThrow(() -> new RuntimeException("Imóvel não encontrado"));
                manutencoes = manutencaoRepository.findByImovelId(idImovel);
                tituloRelatorio = "Relatório de Gastos por Imóvel";
                subtitulo = "Código do Imóvel: " + imovel.getCodigoImovel();
            } else if (idSetorPublico != null) {
                SetorPublico setor = setorPublicoRepository.findById(idSetorPublico)
                        .orElseThrow(() -> new RuntimeException("Setor Público não encontrado"));
                manutencoes = manutencaoRepository.findByImovelSetorPublicoId(idSetorPublico);
                tituloRelatorio = "Relatório de Gastos por Setor Público";
                subtitulo = "Setor Público: " + setor.getNome();
            } else {
                throw new IllegalArgumentException("Informe um ID de Imóvel ou Setor Público.");
            }

            BigDecimal totalGasto = manutencoes.stream()
                    .map(Manutencao::getValorGasto)
                    .filter(Objects::nonNull)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            // 1. Configuração de Fontes
            Font fonteCabecalho = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18, Color.DARK_GRAY);
            Font fonteSubCabecalho = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14, Color.BLACK);
            Font fonteTextoBold = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, Color.BLACK);
            Font fonteTexto = FontFactory.getFont(FontFactory.HELVETICA, 10);

            // 2. Logo
            try {
                Image logo = Image.getInstance(getClass().getResource("/images/Logo.png"));
                logo.scaleToFit(100, 50);
                logo.setAlignment(Element.ALIGN_CENTER);
                document.add(logo);
            } catch (Exception e) {
                System.err.println("Erro ao carregar logo: " + e.getMessage());
            }

            // 3. Título e Cabeçalho
            Paragraph paragraphTitulo = new Paragraph(tituloRelatorio, fonteCabecalho);
            paragraphTitulo.setAlignment(Element.ALIGN_CENTER);
            paragraphTitulo.setSpacingAfter(10);
            document.add(paragraphTitulo);

            // Informações do Filtro e Data
            PdfPTable infoTable = new PdfPTable(2);
            infoTable.setWidthPercentage(100);
            infoTable.setSpacingAfter(20);
            infoTable.setWidths(new float[] { 1f, 1f });

            PdfPCell cellFiltro = new PdfPCell(new Phrase(subtitulo, fonteTextoBold));
            cellFiltro.setBorder(Rectangle.NO_BORDER);
            cellFiltro.setHorizontalAlignment(Element.ALIGN_LEFT);
            infoTable.addCell(cellFiltro);

            DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
            PdfPCell cellData = new PdfPCell(
                    new Phrase("Gerado em: " + LocalDateTime.now().format(dateTimeFormatter), fonteTextoBold));
            cellData.setBorder(Rectangle.NO_BORDER);
            cellData.setHorizontalAlignment(Element.ALIGN_RIGHT);
            infoTable.addCell(cellData);

            document.add(infoTable);

            // 4. Totais
            NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
            Paragraph totalParagraph = new Paragraph("Gastos Totais: " + currencyFormat.format(totalGasto),
                    fonteSubCabecalho);
            totalParagraph.setAlignment(Element.ALIGN_RIGHT);
            totalParagraph.setSpacingAfter(20);
            document.add(totalParagraph);

            // 5. Tabela (Agora com 6 colunas)
            PdfPTable tabela = new PdfPTable(6);
            tabela.setWidthPercentage(100);
            tabela.setWidths(new float[] { 2f, 3f, 2f, 2f, 2f, 2f });

            // Header
            adicionarCellHeader(tabela, "Cód. Imóvel");
            adicionarCellHeader(tabela, "Tipo de Manutenção");
            adicionarCellHeader(tabela, "Data Início");
            adicionarCellHeader(tabela, "Data Fim");
            adicionarCellHeader(tabela, "Valor Orçado");
            adicionarCellHeader(tabela, "Valor Gasto");

            // Dados
            DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

            for (Manutencao m : manutencoes) {
                String codImovel = (m.getImovel() != null) ? m.getImovel().getCodigoImovel() : "-";
                adicionarCell(tabela, codImovel, fonteTexto);
                adicionarCell(tabela, m.getTipoManutencoes(), fonteTexto);
                adicionarCell(tabela,
                        m.getDataInicioExecucao() != null ? m.getDataInicioExecucao().format(dateFormatter) : "-",
                        fonteTexto);
                adicionarCell(tabela,
                        m.getDataFinalizacaoExecucao() != null ? m.getDataFinalizacaoExecucao().format(dateFormatter)
                                : "-",
                        fonteTexto);
                adicionarCell(tabela, m.getValorOrcado() != null ? currencyFormat.format(m.getValorOrcado()) : "-",
                        fonteTexto);
                adicionarCell(tabela, m.getValorGasto() != null ? currencyFormat.format(m.getValorGasto()) : "-",
                        fonteTexto);
            }

            document.add(tabela);

        } catch (DocumentException e) {
            e.printStackTrace();
            throw new RuntimeException("Erro ao gerar PDF", e);
        } finally {
            document.close();
        }

        return Base64.getEncoder().encodeToString(baos.toByteArray());
    }

    private void adicionarCellHeader(PdfPTable tabela, String texto) {
        PdfPCell cell = new PdfPCell(
                new Phrase(texto, FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10, Color.WHITE)));
        cell.setBackgroundColor(Color.DARK_GRAY);
        cell.setPadding(5);
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        tabela.addCell(cell);
    }

    private void adicionarCell(PdfPTable tabela, String texto, Font font) {
        PdfPCell cell = new PdfPCell(new Phrase(texto, font));
        cell.setPadding(5);
        tabela.addCell(cell);
    }

    public String gerarRelatorioAtivosPorImovel(Long idImovel) {
        Document document = new Document(PageSize.A4);
        ByteArrayOutputStream baos = new ByteArrayOutputStream();

        try {
            PdfWriter.getInstance(document, baos);
            document.open();

            // Buscar Imóvel
            Imovel imovel = imovelRepository.findById(idImovel)
                    .orElseThrow(() -> new RuntimeException("Imóvel não encontrado"));

            // Buscar Ativos
            List<Ativo> ativos = ativoRepository.findByImovelId(idImovel);

            // Configuração de Fontes
            Font fonteCabecalho = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18, Color.DARK_GRAY);
            Font fonteTextoBold = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, Color.BLACK);
            Font fonteTexto = FontFactory.getFont(FontFactory.HELVETICA, 10);

            // Logo
            try {
                Image logo = Image.getInstance(getClass().getResource("/images/Logo.png"));
                logo.scaleToFit(100, 50);
                logo.setAlignment(Element.ALIGN_CENTER);
                document.add(logo);
            } catch (Exception e) {
                System.err.println("Erro ao carregar logo: " + e.getMessage());
            }

            // Título
            Paragraph titulo = new Paragraph("Relatório de Ativos por Imóvel", fonteCabecalho);
            titulo.setAlignment(Element.ALIGN_CENTER);
            titulo.setSpacingAfter(10);
            document.add(titulo);

            // Informações do Imóvel e Data
            PdfPTable infoTable = new PdfPTable(2);
            infoTable.setWidthPercentage(100);
            infoTable.setSpacingAfter(20);
            infoTable.setWidths(new float[] { 1f, 1f });

            PdfPCell cellImovel = new PdfPCell(
                    new Phrase("Código do Imóvel: " + imovel.getCodigoImovel(), fonteTextoBold));
            cellImovel.setBorder(Rectangle.NO_BORDER);
            cellImovel.setHorizontalAlignment(Element.ALIGN_LEFT);
            infoTable.addCell(cellImovel);

            DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
            PdfPCell cellData = new PdfPCell(
                    new Phrase("Gerado em: " + LocalDateTime.now().format(dateTimeFormatter), fonteTextoBold));
            cellData.setBorder(Rectangle.NO_BORDER);
            cellData.setHorizontalAlignment(Element.ALIGN_RIGHT);
            infoTable.addCell(cellData);

            document.add(infoTable);

            // Tabela de Ativos (4 colunas)
            PdfPTable tabela = new PdfPTable(4);
            tabela.setWidthPercentage(100);
            tabela.setWidths(new float[] { 2f, 4f, 2f, 3f });

            // Header
            adicionarCellHeader(tabela, "Código Patrimônio");
            adicionarCellHeader(tabela, "Descrição");
            adicionarCellHeader(tabela, "Valor");
            adicionarCellHeader(tabela, "Localização");

            // Dados
            NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

            for (Ativo a : ativos) {
                adicionarCell(tabela, a.getCodigoPatrimonio() != null ? a.getCodigoPatrimonio() : "-", fonteTexto);
                adicionarCell(tabela, a.getDescricao() != null ? a.getDescricao() : "-", fonteTexto);
                adicionarCell(tabela,
                        a.getValorAquisicao() != null ? currencyFormat.format(a.getValorAquisicao()) : "-", fonteTexto);
                adicionarCell(tabela, a.getLocalizacaoAtual() != null ? a.getLocalizacaoAtual() : "-", fonteTexto);
            }

            document.add(tabela);

        } catch (DocumentException e) {
            e.printStackTrace();
            throw new RuntimeException("Erro ao gerar PDF", e);
        } finally {
            document.close();
        }

        return Base64.getEncoder().encodeToString(baos.toByteArray());
    }
}
