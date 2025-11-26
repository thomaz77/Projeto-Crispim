package com.finan.orcamento.repositories;
import com.finan.orcamento.model.OrcamentoModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.math.BigDecimal;
import java.util.List;

@Repository
public interface OrcamentoRepository extends JpaRepository<OrcamentoModel, Long> {
    // Busca diferente (filtrando pela data de lançamento)
    List<OrcamentoModel> findByDataLancamentoBetween(LocalDate inicio, LocalDate fim);
    List<OrcamentoModel> findByCustoEstimadoBetween(BigDecimal min, BigDecimal max);
}