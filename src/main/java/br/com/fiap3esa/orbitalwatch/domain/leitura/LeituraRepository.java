package br.com.fiap3esa.orbitalwatch.domain.leitura;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface LeituraRepository extends JpaRepository<Leitura, Long> {
    Page<Leitura> findAllBySensorId(Long sensorId, Pageable paginacao);
    List<Leitura> findAllBySensorIdAndRegistradaEmBetween(Long sensorId, LocalDateTime inicio, LocalDateTime fim);
    List<Leitura> findAllByAnomaliaTrue();
}
