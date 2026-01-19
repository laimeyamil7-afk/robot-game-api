package com.laime.yamil.robot_game_api.controllers;

import com.laime.yamil.robot_game_api.dto.CommandDto;
import com.laime.yamil.robot_game_api.dto.RobotDto;
import com.laime.yamil.robot_game_api.models.Direction;
import com.laime.yamil.robot_game_api.models.Robot;
import com.laime.yamil.robot_game_api.service.RobotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RobotController {

    @Autowired
    private RobotService robotService;

    @GetMapping("/api/robot/")
    public Robot get() {
        return robotService.get();
    }

    @PostMapping("/api/robot/")
    public void create(@RequestBody RobotDto robot) {
        System.out.println(robot);
    }

    @PostMapping("/api/robot/command/")
    public void sendCommand(@RequestBody CommandDto commands) {
        robotService.sendCommands(commands.getCommands());
    }

    @PostMapping("/api/robot/reset/")
    public void resetRobot() {
        robotService.reset();
    }
}
