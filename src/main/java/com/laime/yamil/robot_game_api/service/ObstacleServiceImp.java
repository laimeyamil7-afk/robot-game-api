package com.laime.yamil.robot_game_api.service;

import com.laime.yamil.robot_game_api.dto.ObstacleDto;
import com.laime.yamil.robot_game_api.models.Obstacle;
import com.laime.yamil.robot_game_api.repository.ObstacleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ObstacleServiceImp implements ObstacleService {

    @Autowired
    private ObstacleRepository obstacleRepository;

    @Override
    public List<Obstacle> findAll() {
        return obstacleRepository.findAll();
    }
}
