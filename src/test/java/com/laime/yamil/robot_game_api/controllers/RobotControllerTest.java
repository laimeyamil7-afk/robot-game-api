package com.laime.yamil.robot_game_api.controllers;

import com.laime.yamil.robot_game_api.dto.CommandDto;
import com.laime.yamil.robot_game_api.service.RobotService;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@RunWith(MockitoJUnitRunner.class)
public class RobotControllerTest {
/*
    @Mock
    private RobotService robotService;

    @InjectMocks
    private RobotController controller;

    @Test
    public void whenSendCommand_callService() {
        //controller = new RobotController();
        CommandDto commandDto = new CommandDto();
        List<String> commandsList = new ArrayList<>();
        commandsList.add("F");
        commandDto.setCommands(commandsList);

        controller.sendCommand(commandDto);

        verify(robotService, times(1)).sendCommand("F");

    }

    @Test
    public void whenSendCommand_FRF_callService() {
        //controller = new RobotController();
        CommandDto commandDto = new CommandDto();
        List<String> commandsList = new ArrayList<>();
        commandsList.add("F");
        commandsList.add("R");
        commandsList.add("F");
        commandDto.setCommands(commandsList);

        controller.sendCommand(commandDto);

        verify(robotService, times(3)).sendCommand(any());

    }
*/
}
