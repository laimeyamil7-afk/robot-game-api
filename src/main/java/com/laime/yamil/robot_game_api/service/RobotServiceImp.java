package com.laime.yamil.robot_game_api.service;

import com.laime.yamil.robot_game_api.models.Direction;
import com.laime.yamil.robot_game_api.models.Robot;
import com.laime.yamil.robot_game_api.repository.RobotRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RobotServiceImp implements RobotService{

    @Autowired
    RobotRepository robotRepository;

    @Override
    public Robot get() {
        List<Robot> robotList = robotRepository.findAll();

        // Si no hay robot en la base de datos, crear uno nuevo
        if (robotList.isEmpty()) {
            Robot newRobot = new Robot();
            newRobot.setX(0);  // Posición inicial X
            newRobot.setY(0);  // Posición inicial Y
            newRobot.setDirection(Direction.NORTH);  // Dirección inicial
            return robotRepository.save(newRobot);
        }

        Robot robot = robotList.get(0);
        //OPCIONAL si queremos que siempre empiece en (0,0)
        // robot.setX(0);
        // robot.setY(0);
        // robot.setDirection(Direction.NORTH);
        // robotRepository.save(robot);
        return robot;
    }

    @Override
    public void sendCommands(List<String> commands) {
        Robot robot = get();

        for (String command : commands) {
            processCommand(robot, command);
        }

        robotRepository.save(robot);

        /*
        if("F".equalsIgnoreCase(command) && Direction.NORTH.equals(robot.getDirection())) {
            int posYFinal = robot.getY() - 1;
            robot.setY(posYFinal);
        }*/
    }

    @Override
    public void reset() {
        List<Robot> robotList = robotRepository.findAll();
        if (!robotList.isEmpty()) {
            Robot robot = robotList.get(0);
            robot.setX(0);
            robot.setY(0);
            robot.setDirection(Direction.NORTH);
            robotRepository.save(robot);
        }
    }

    private void processCommand(Robot robot, String command) {

        System.out.println("ANTES -> direction: " + robot.getDirection()
                + " | x=" + robot.getX()
                + " | y=" + robot.getY()
                + " | command=" + command);

        switch (command.toUpperCase()) {

            case "R" -> robot.setDirection(turnRight(robot.getDirection()));
            case "L" -> robot.setDirection(turnLeft(robot.getDirection()));
            case "F" -> moveForward(robot);
            case "B" -> moveBack(robot);
        }

        System.out.println("DESPUES -> direction: " + robot.getDirection()
                + " | x=" + robot.getX()
                + " | y=" + robot.getY());

    }

    private void moveForward(Robot robot) {
        int x = robot.getX();
        int y = robot.getY();

        switch (robot.getDirection()) {

            case NORTH -> {
                if (y > 0) {
                    robot.setY(y - 1);
                }
            }

            case SOUTH -> robot.setY(y + 1);

            case EAST -> robot.setX(x + 1);

            case WEST -> {
                if (x > 0) {
                    robot.setX(x - 1);
                }
            }
        }
    }

    private void moveBack(Robot robot) {
        int x = robot.getX();
        int y = robot.getY();

        switch (robot.getDirection()) {

            case NORTH -> robot.setY(y + 1);

            case SOUTH -> {
                if (y > 0) {
                    robot.setY(y - 1);
                }
            }

            case EAST -> {
                if (x > 0) {
                    robot.setX(x - 1);
                }
            }

            case WEST -> robot.setX(x + 1);
        }
    }

    private Direction turnRight(Direction direction) {
        return switch (direction) {
            case NORTH -> Direction.EAST;
            case EAST  -> Direction.SOUTH;
            case SOUTH -> Direction.WEST;
            case WEST  -> Direction.NORTH;
        };
    }

    private Direction turnLeft(Direction direction) {
        return switch (direction) {
            case NORTH -> Direction.WEST;
            case WEST  -> Direction.SOUTH;
            case SOUTH -> Direction.EAST;
            case EAST  -> Direction.NORTH;
        };
    }


}
