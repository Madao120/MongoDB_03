package org.example.repository;

import org.example.model.Pokemon;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PokemonRepository extends MongoRepository<Pokemon, String> {
    // Buscar un pokemon según el dueño
    List<Pokemon> findByIdAdestrador_id(String idAdestrador);
}
