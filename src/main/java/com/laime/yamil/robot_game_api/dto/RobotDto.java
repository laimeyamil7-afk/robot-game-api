package com.laime.yamil.robot_game_api.dto;

import com.laime.yamil.robot_game_api.models.Direction;
import lombok.Data;

@Data
public class RobotDto {
    private Integer x;
    private Integer y;
    private Direction direction;
}
