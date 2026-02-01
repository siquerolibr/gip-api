package tcc.com.gerenciamento.imoveis.publicos.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import tcc.com.gerenciamento.imoveis.publicos.dto.contrato.ContratoFiltroDTO;
import tcc.com.gerenciamento.imoveis.publicos.model.Contrato;

public interface ContratoRepositoryCustom {
    Page<Contrato> filtrarContratos(ContratoFiltroDTO filtro, Pageable pageable);
}
