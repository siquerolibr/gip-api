package tcc.com.gerenciamento.imoveis.publicos.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;
import tcc.com.gerenciamento.imoveis.publicos.dto.contrato.ContratoFiltroDTO;
import tcc.com.gerenciamento.imoveis.publicos.model.Contrato;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ContratoRepositoryImpl implements ContratoRepositoryCustom {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Page<Contrato> filtrarContratos(ContratoFiltroDTO filtro, Pageable pageable) {
        var criteriaBuilder = entityManager.getCriteriaBuilder();
        var query = criteriaBuilder.createQuery(Contrato.class);
        var contrato = query.from(Contrato.class);

        List<Predicate> predicates = new ArrayList<>();

        // Filtros específicos
        if (filtro.getFiltroTipoContrato() != null && !filtro.getFiltroTipoContrato().isEmpty()) {
            predicates.add(criteriaBuilder.equal(contrato.get("tipoContrato"), filtro.getFiltroTipoContrato()));
        }

        if (filtro.getFiltroIdImovel() != null) {
            predicates.add(criteriaBuilder.equal(contrato.get("imovel").get("id"), filtro.getFiltroIdImovel()));
        }

        if (filtro.getFiltroContratante() != null && !filtro.getFiltroContratante().isEmpty()) {
            String contratanteTerm = "%" + filtro.getFiltroContratante().toLowerCase() + "%";
            predicates.add(criteriaBuilder.like(criteriaBuilder.lower(contrato.get("contratante")), contratanteTerm));
        }

        if (filtro.getFiltroDataInicio() != null) {
            predicates.add(criteriaBuilder.greaterThanOrEqualTo(contrato.get("dataInicio"), filtro.getFiltroDataInicio()));
        }

        if (filtro.getFiltroDataTermino() != null) {
            predicates.add(criteriaBuilder.lessThanOrEqualTo(contrato.get("dataTermino"), filtro.getFiltroDataTermino()));
        }

        if (filtro.getFiltroStatus() != null && !filtro.getFiltroStatus().isEmpty()) {
            predicates.add(criteriaBuilder.equal(contrato.get("status"), filtro.getFiltroStatus()));
        }


        query.where(predicates.toArray(new Predicate[0]));

        // Ordenação
        if (pageable.getSort().isSorted()) {
            List<Order> orders = new ArrayList<>();
            pageable.getSort().forEach(order -> {
                if (order.isAscending()) {
                    orders.add(criteriaBuilder.asc(contrato.get(order.getProperty())));
                } else {
                    orders.add(criteriaBuilder.desc(contrato.get(order.getProperty())));
                }
            });
            query.orderBy(orders);
        }

        // Paginação
        TypedQuery<Contrato> typedQuery = entityManager.createQuery(query);
        typedQuery.setFirstResult((int) pageable.getOffset());
        typedQuery.setMaxResults(pageable.getPageSize());

        // Contagem total para a paginação
        var countQuery = criteriaBuilder.createQuery(Long.class);
        var contratoCount = countQuery.from(Contrato.class);
        countQuery.select(criteriaBuilder.count(contratoCount));
        countQuery.where(predicates.toArray(new Predicate[0]));
        Long count = entityManager.createQuery(countQuery).getSingleResult();

        List<Contrato> resultList = typedQuery.getResultList();
        return new PageImpl<>(resultList, pageable, count);
    }
}