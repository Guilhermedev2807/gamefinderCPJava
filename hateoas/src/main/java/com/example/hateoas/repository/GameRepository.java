package com.example.hateoas.repository;

import com.example.hateoas.model.Game;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GameRepository extends JpaRepository<Game, Long> {

    // Procura jogos paginados por ID do Gênero
    Page<Game> findByGenreId(Long genreId, Pageable pageable);

    // Procura jogos paginados por ID da Plataforma
    Page<Game> findByPlatformId(Long platformId, Pageable pageable);
}