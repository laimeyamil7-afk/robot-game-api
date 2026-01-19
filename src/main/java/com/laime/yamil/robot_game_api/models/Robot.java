package com.laime.yamil.robot_game_api.models;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "robot")
public class Robot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private long id;

    @Column(name = "posx")
    private Integer x;

    @Column(name = "posy")
    private Integer y;

    @Enumerated(EnumType.STRING)
    @Column(name = "direction")
    private Direction direction;
}
