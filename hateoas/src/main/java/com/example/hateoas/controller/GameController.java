package com.example.hateoas.controller;

import com.example.hateoas.model.Game;
import com.example.hateoas.repository.GameRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedResourcesAssembler;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.PagedModel;
import org.springframework.hateoas.Link;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/games")
@CrossOrigin(origins = "*") // Permite que o front-end se conecte à API sem erros de CORS
public class GameController {

    @Autowired
    private GameRepository gameRepository;

    @Autowired
    private PagedResourcesAssembler<Game> pagedAssembler;

    // GET /games -> Retorna todos os jogos com paginação e HATEOAS
    @GetMapping
    public ResponseEntity<PagedModel<EntityModel<Game>>> getAllGames(Pageable pageable) {
        Page<Game> gamesPage = gameRepository.findAll(pageable);

        PagedModel<EntityModel<Game>> pagedModel = pagedAssembler.toModel(gamesPage, game -> {
            EntityModel<Game> model = EntityModel.of(game);
            // Link dinâmico "self" para cada jogo individual da lista
            model.add(linkTo(methodOn(GameController.class).getGameById(game.getId())).withSelfRel().withTitle(game.getTitle()));
            return model;
        });

        return ResponseEntity.ok(pagedModel);
    }

    // GET /games/{id} -> Detalhes de um jogo com os links hipermídia específicos exigidos
    @GetMapping("/{id}")
    public ResponseEntity<EntityModel<Game>> getGameById(@PathVariable Long id) {
        Game game = gameRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Jogo não encontrado com o id: " + id));

        EntityModel<Game> model = EntityModel.of(game);

        // 1. Link "self"
        model.add(linkTo(methodOn(GameController.class).getGameById(id)).withSelfRel().withTitle(game.getTitle()));

        // 2. Link "same-genre" (Filtrar pelo mesmo género)
        model.add(linkTo(methodOn(GameController.class).getGamesByGenre(game.getGenre().getId(), Pageable.unpaged()))
                .withRel("same-genre").withTitle("Games in " + game.getGenre().getName() + " genre"));

        // 3. Link "same-platform" (Filtrar pela mesma plataforma)
        model.add(linkTo(methodOn(GameController.class).getGamesByPlatform(game.getPlatform().getId(), Pageable.unpaged()))
                .withRel("same-platform").withTitle("Games on " + game.getPlatform().getName()));

        // 4. Link "remove-from-wishlist" fictício para bater com o padrão visual do slide
        model.add(Link.of("http://localhost:8080/games/wishlist/" + id)
                .withRel("remove-from-wishlist").withTitle("Remove " + game.getTitle() + " from wishlist").withType("GET"));

        return ResponseEntity.ok(model);
    }

    // GET /games/genres/{genreId} -> Jogos filtrados por género
    @GetMapping("/genres/{genreId}")
    public ResponseEntity<PagedModel<EntityModel<Game>>> getGamesByGenre(@PathVariable Long genreId, Pageable pageable) {
        Page<Game> gamesPage = gameRepository.findByGenreId(genreId, pageable);
        PagedModel<EntityModel<Game>> pagedModel = pagedAssembler.toModel(gamesPage, game ->
                EntityModel.of(game, linkTo(methodOn(GameController.class).getGameById(game.getId())).withSelfRel())
        );
        return ResponseEntity.ok(pagedModel);
    }

    // GET /games/platforms/{platformId} -> Jogos filtrados por plataforma
    @GetMapping("/platforms/{platformId}")
    public ResponseEntity<PagedModel<EntityModel<Game>>> getGamesByPlatform(@PathVariable Long platformId, Pageable pageable) {
        Page<Game> gamesPage = gameRepository.findByPlatformId(platformId, pageable);
        PagedModel<EntityModel<Game>> pagedModel = pagedAssembler.toModel(gamesPage, game ->
                EntityModel.of(game, linkTo(methodOn(GameController.class).getGameById(game.getId())).withSelfRel())
        );
        return ResponseEntity.ok(pagedModel);
    }
}