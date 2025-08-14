package br.com.fiap.ufo.Repository;

import br.com.fiap.ufo.model.UfoSighting;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UfoSightingRepository extends JpaRepository<UfoSighting, Long>{
    
}
