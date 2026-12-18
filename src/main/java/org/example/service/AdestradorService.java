package org.example.service;

import org.example.model.Adestrador;
import org.example.repository.AdestradorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AdestradorService {

    @Autowired
    private AdestradorRepository adestradorRepository;

    @Autowired
    public AdestradorService(AdestradorRepository adestradorRepository) {
        this.adestradorRepository = adestradorRepository;
    }

    // Hacemos el crud

    // Crear o actualizar un adestrador
    public Adestrador upsert(Adestrador adestrador) {
        return adestradorRepository.save(adestrador);
    }

    // Listar todos los adestradores
    public List<Adestrador> list() {
        return adestradorRepository.findAll();
    }

    // Obtener un adestrador por ID
    public Optional<Adestrador> getById(String id) {
        return adestradorRepository.findById(id);
    }

    // Upadte an adestrador by ID
    public Adestrador updateById(String id, Adestrador adestrador) {
        Optional<Adestrador> existingAdestrador = adestradorRepository.findById(id);
        if (existingAdestrador.isPresent()) {
            Adestrador updatedAdestrador = existingAdestrador.get();
            updatedAdestrador.setNome(adestrador.getNome());
            updatedAdestrador.setIdade(adestrador.getIdade());
            return adestradorRepository.save(updatedAdestrador);
        } else {
            return null; // or throw an exception
        }
    }

    // Delete an adestrador by ID
    public void deleteById(String id) {
        adestradorRepository.deleteById(id);
    }
}
