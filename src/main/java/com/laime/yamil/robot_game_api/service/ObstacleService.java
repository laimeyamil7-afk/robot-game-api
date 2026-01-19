package com.laime.yamil.robot_game_api.service;

import com.laime.yamil.robot_game_api.dto.ObstacleDto;
import com.laime.yamil.robot_game_api.models.Obstacle;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public interface ObstacleService {
    public List<Obstacle> findAll();
}
