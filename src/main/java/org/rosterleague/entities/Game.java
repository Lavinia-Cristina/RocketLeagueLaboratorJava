package org.rosterleague.entities;

import jakarta.persistence.*;

import java.io.Serial;
import java.io.Serializable;

@Entity
@Table(name = "PERSISTENCE_ROSTER_GAME")


public class Game implements Serializable{
@Serial
private static final long serialVersionUID = 1L;
    private Long id;
    private League league;
    private Team teamA;
    private Team teamB;
    private int scoreA;
    private int scoreB;


    public Game() {

    }


    public Game(League league, Team teamA, Team teamB, int scoreA, int scoreB){
        this.league = league;
        this.teamA = teamA;
        this.teamB = teamB;
        this.scoreA = scoreA;
        this.scoreB = scoreB;
    }


@Id
@GeneratedValue(strategy = GenerationType.AUTO)
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
@ManyToOne
    public League getLeague() {
        return league;
    }

    public void setLeague(League league) {
        this.league = league;
    }
@ManyToOne
    public Team getTeamA() {
        return teamA;
    }

    public void setTeamA(Team teamA) {
        this.teamA = teamA;
    }

    @ManyToOne
    public Team getTeamB() {
        return teamB;
    }

    public void setTeamB(Team teamB) {
        this.teamB = teamB;
    }

    public int getScoreA() {
        return scoreA;
    }

    public void setScoreA(int scoreA) {
        this.scoreA = scoreA;
    }

    public int getScoreB() {
        return scoreB;
    }

    public void setScoreB(int scoreB) {
        this.scoreB = scoreB;
    }

    @Transient
    public int getPointsA(){
        if(scoreA > scoreB){
            return 3;
        }
        if(scoreA == scoreB){
            return 1;
        }
        return 0;
    }


    @Transient
    public int getPointsB(){
        if(scoreB > scoreA){
            return 3;
        }
        if(scoreB == scoreA){
            return 1;
        }
        return 0;
    }


}
