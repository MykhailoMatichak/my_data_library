package com.pet_project.my_data_library.service;

import com.pet_project.my_data_library.persistence.entity.Game;
import com.pet_project.my_data_library.persistence.repository.GameRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;
import java.util.UUID;

@Service
@Validated
public class GameService {

    @Autowired
    private GameRepository gameRepository;

    public List<Game> getAllGames() {
        return gameRepository.findAll();
    }

    public Game addGame(Game game) {
        return gameRepository.save(game);
    }

    public void deleteGame(UUID id) {
        gameRepository.deleteById(id);
    }
}
