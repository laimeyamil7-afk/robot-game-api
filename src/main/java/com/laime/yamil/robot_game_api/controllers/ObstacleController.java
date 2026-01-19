package com.laime.yamil.robot_game_api.controllers;

import com.laime.yamil.robot_game_api.dto.ObstacleDto;
import com.laime.yamil.robot_game_api.models.Obstacle;
import com.laime.yamil.robot_game_api.service.ObstacleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ObstacleController {

    @Autowired
    private ObstacleService obstacleService;

    @PostMapping("api/obstacle/")
    public void create(ObstacleDto obstacle) {
        System.out.println(obstacle);
    }

    @GetMapping("/api/obstacle/")
    public List<Obstacle> findAll() {
        return obstacleService.findAll();
    }
}
