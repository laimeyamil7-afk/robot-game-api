package com.laime.yamil.robot_game_api.service;

import com.laime.yamil.robot_game_api.models.Robot;

import java.util.List;

public interface RobotService {
    public Robot get();

    void sendCommands(List<String> commands);

    void reset();
}
