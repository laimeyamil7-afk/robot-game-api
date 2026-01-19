package com.laime.yamil.robot_game_api.repository;

import com.laime.yamil.robot_game_api.models.Robot;
import org.springframework.data.jpa.repository.JpaRepository;


public interface RobotRepository extends JpaRepository<Robot, Long> {
}
