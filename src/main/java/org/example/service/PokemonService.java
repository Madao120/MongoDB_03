package org.example.service;

import org.example.model.Adestrador;
import org.example.model.Pokemon;
import org.example.repository.AdestradorRepository;
import org.example.repository.PokemonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PokemonService {

    @Autowired
    private PokemonRepository pokemonRepository;

    @Autowired
    public PokemonService(PokemonRepository pokemonRepository) {
        this.pokemonRepository = pokemonRepository;
    }

    @Autowired
    private AdestradorRepository adestradorRepository;

    // Guardar
    public Pokemon upsert(Pokemon pokemon) {
        return pokemonRepository.save(pokemon);
    }

    // Listar thodo
    public List<Pokemon> list() {
        return pokemonRepository.findAll();
    }

    // Listiar por id
    public Optional<Pokemon> getById(String id) {
        return pokemonRepository.findById(id);
    }

    // Actualizar
    public Pokemon updateById(String id, Pokemon pokemon) {
        Optional<Pokemon> existingPokemon = pokemonRepository.findById(id);
        if (existingPokemon.isPresent()) {
            Pokemon updatedPokemon = existingPokemon.get();
            updatedPokemon.setNome(pokemon.getNome());
            updatedPokemon.setTipo(pokemon.getTipo());
            updatedPokemon.setIdAdestrador(pokemon.getIdAdestrador());
            return pokemonRepository.save(updatedPokemon);
        } else {
            return null; // or throw an exception
        }
    }

    // Eliminar
    public void deleteById(String id) {
        pokemonRepository.deleteById(id);
    }

    public Optional<Adestrador> getAdestradorByPokemonId(String idPokemon) {
        Optional<Pokemon> pokemonOptional = pokemonRepository.findById(idPokemon);

        if (pokemonOptional.isEmpty() || pokemonOptional.get().getIdAdestrador() == null) {
            return Optional.empty();
        }

        return adestradorRepository.findById(pokemonOptional.get().getIdAdestrador());
    }
}
