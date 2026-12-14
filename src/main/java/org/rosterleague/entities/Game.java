package org.rosterleague.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.io.Serializable;

@Entity
@Table(name = "PERSISTENCE_ROSTER_GAME")


public class Game implements Serializable{

    private Long id;
    private League league;
    private Team tamA;
    private Team tamB;
    private int scoreA;
    private int scoreB;

}
