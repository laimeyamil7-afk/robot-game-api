package com.laime.yamil.robot_game_api.services;


import com.laime.yamil.robot_game_api.controllers.RobotController;
import com.laime.yamil.robot_game_api.dto.CommandDto;
import com.laime.yamil.robot_game_api.models.Direction;
import com.laime.yamil.robot_game_api.models.Robot;
import com.laime.yamil.robot_game_api.repository.RobotRepository;
import com.laime.yamil.robot_game_api.service.RobotService;
import com.laime.yamil.robot_game_api.service.RobotServiceImp;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@RunWith(MockitoJUnitRunner.class)
public class RobotServiceImpTest {
/*
    @Mock
    private RobotRepository robotRepository;

    @InjectMocks
    private RobotServiceImp service;

    @Test
    public void whenSendCommand_callService() {

        Robot robot = new Robot();
        robot.setX(5);
        robot.setY(5);
        robot.setDirection(Direction.NORTH);
        List<Robot> robotList = new ArrayList<>();
        robotList.add(robot);

        when(robotRepository.findAll()).thenReturn(robotList);

        service.sendCommand("F");
        Robot finalRobot = new Robot();
        finalRobot.setX(5);
        finalRobot.setY(4);
        finalRobot.setDirection(Direction.NORTH);

        verify(robotRepository, times(1)).save(finalRobot);



    }
    */
}
