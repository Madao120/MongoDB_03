package org.example.controller;

import io.swagger.v3.oas.annotations.Operation;
import org.example.dto.PokemonAdestradorDTO;
import org.example.model.Adestrador;
import org.example.model.Pokemon;
import org.example.repository.AdestradorRepository;
import org.example.repository.PokemonRepository;
import org.example.service.AdestradorService;
import org.example.service.PokemonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(RestExample.MAPPING)
public class RestExample {

    public static final String MAPPING = "/pokemons";

    ////////// Pokemon /////////

    @Autowired
    private PokemonRepository pokemonRepository;

    @Autowired
    PokemonService pokemonService;

    @Operation(summary = "Método que saúda")
    @PostMapping("/saudo")
    public String saudo() {
        return "Boas! parece que isto, contra todo pronostico, funciona";
    }


    @Operation(summary = "Crear un novo pokemon")
    @PostMapping("/pokemon")
    public ResponseEntity<PokemonAdestradorDTO> crearPokemon( @RequestBody PokemonAdestradorDTO dto) {

        if (dto == null || dto.getPokemon() == null || dto.getAdestrador() == null) {
            return ResponseEntity.badRequest().build();
        }

        Adestrador adestrador = adestradorService.upsert(dto.getAdestrador());

        Pokemon pokemon = dto.getPokemon();
        pokemon.setIdAdestrador(adestrador.getId());

        Pokemon pokemonGardado = pokemonService.upsert(pokemon);

        return ResponseEntity.status(201)
                .body(new PokemonAdestradorDTO(pokemonGardado, adestrador));
    }


    @Operation(summary = "Obter todas as pokemons")
    @GetMapping("/pokemons")
    public List<Pokemon> obterPokemons() {
        return pokemonService.list();
    }

    @Operation(summary = "Obter pokemon por ID")
    @GetMapping("/pokemon/{id}")
    public ResponseEntity<Pokemon> obterPokemonPorId(@PathVariable String id) {
        Optional<Pokemon> pokemon = pokemonService.getById(id);
        return pokemon.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Actualizar unha pokemon")
    @PutMapping("/pokemon/{id}")
    public ResponseEntity<Pokemon> actualizarPokemon(@PathVariable String id, @RequestBody Pokemon pokemonDetails) {
        Optional<Pokemon> pokemonOptional = pokemonService.getById(id);
        if (pokemonOptional.isPresent()) {
            Pokemon pokemon = pokemonOptional.get();
            pokemon.setNome(pokemonDetails.getNome());
            pokemon.setHabilidades(pokemonDetails.getHabilidades());
            pokemon.setNivel(pokemonDetails.getNivel());
            pokemon.setTipo(pokemonDetails.getTipo());
            pokemon.setIdAdestrador(pokemonDetails.getIdAdestrador());
            Pokemon pokemonActualizada = pokemonService.upsert(pokemon);
            return ResponseEntity.ok(pokemonActualizada);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Eliminar un pokemon")
    @DeleteMapping("/pokemon/{id}")
    public ResponseEntity<Void> eliminarPokemon(@PathVariable String id) {
        if (pokemonRepository.existsById(id)) {
            pokemonRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    ////////// Adestrador /////////

    @Autowired
    private AdestradorRepository adestradorRepository;

    @Autowired
    AdestradorService adestradorService;

    @Operation(summary = "Obter adestrador por ID")
    @GetMapping("/adestrador/{id}")
    public ResponseEntity<Adestrador> obterAdestradorPorId(@PathVariable String id) {
        Optional<Adestrador> adestrador = adestradorService.getById(id);
        return adestrador.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Actualizar unha adestrador")
    @PutMapping("/adestrador/{id}")
    public ResponseEntity<Adestrador> actualizarAdestrador(@PathVariable String id, @RequestBody Adestrador adestradorDetails) {
        Optional<Adestrador> adestradorOptional = adestradorService.getById(id);
        if (adestradorOptional.isPresent()) {
            Adestrador adestrador = adestradorOptional.get();
            adestrador.setNome(adestradorDetails.getNome());
            adestrador.setCidade(adestradorDetails.getCidade());
            adestrador.setIdade(adestradorDetails.getIdade());

            Adestrador adestradorActualizada = adestradorService.upsert(adestrador);
            return ResponseEntity.ok(adestradorActualizada);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Eliminar un adestrador")
    @DeleteMapping("/adestrador/{id}")
    public ResponseEntity<Void> eliminarAdestrador(@PathVariable String id) {
        if (adestradorRepository.existsById(id)) {
            adestradorRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    ////////// Pokemon Adestrador /////////
    @Operation(summary = "Obter un pokemon xunto co seu adestrador")
    @GetMapping("/pokemon/{id}/adestrador")
    public ResponseEntity<PokemonAdestradorDTO> obterPokemonEAdestrador(@PathVariable String id) {

        Optional<Pokemon> pokemonOptional = pokemonService.getById(id);
        if (pokemonOptional.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Pokemon pokemon = pokemonOptional.get();
        Optional<Adestrador> adestradorOptional =
                pokemonService.getAdestradorByPokemonId(id);
        if (adestradorOptional.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        PokemonAdestradorDTO dto =
                new PokemonAdestradorDTO(pokemon, adestradorOptional.get());

        return ResponseEntity.ok(dto);
    }
}
