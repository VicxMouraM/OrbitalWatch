package br.com.fiap3esa.orbitalwatch.domain.sensor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SensorRepository extends JpaRepository<Sensor, Long> {
    Page<Sensor> findAllByAtivoTrue(Pageable paginacao);
    List<Sensor> findAllBySateliteId(Long sateliteId);
}
