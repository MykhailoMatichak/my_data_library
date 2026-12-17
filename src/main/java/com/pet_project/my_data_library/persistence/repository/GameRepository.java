package com.pet_project.my_data_library.persistence.repository;

import com.pet_project.my_data_library.persistence.entity.Game;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;


public interface GameRepository extends JpaRepository<Game, UUID> {
}
