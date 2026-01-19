package com.laime.yamil.robot_game_api.repository;

import com.laime.yamil.robot_game_api.models.Obstacle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ObstacleRepository extends JpaRepository<Obstacle, Long> {
}
