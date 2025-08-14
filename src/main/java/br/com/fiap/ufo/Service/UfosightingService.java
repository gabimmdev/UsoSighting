package br.com.fiap.ufo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.fiap.ufo.Repository.UfoSightingRepository;
import br.com.fiap.ufo.model.UfoSighting;

@Service
public class UfosightingService {
    
    private final UfoSightingRepository repository;
    public UfosightingService(UfoSightingRepository repository) {
        this.repository = repository;
    }
    public UfoSighting save(UfoSighting sighting) {
        return repository.save(sighting);
    }
    public List<UfoSighting> findAll() {
        return repository.findAll();
    }
}
