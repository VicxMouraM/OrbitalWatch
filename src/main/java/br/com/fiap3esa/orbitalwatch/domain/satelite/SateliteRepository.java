package br.com.fiap3esa.orbitalwatch.domain.satelite;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SateliteRepository extends JpaRepository<Satelite, Long> {
    Page<Satelite> findAllByAtivoTrue(Pageable paginacao);
}
