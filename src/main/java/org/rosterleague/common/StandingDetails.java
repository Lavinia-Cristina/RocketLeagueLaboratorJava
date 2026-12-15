package org.rosterleague.common;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

public class StandingDetails implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    private String teamId;
    private String teamName;
    private int points;
    private List<PlayerDetails> players;

    public StandingDetails(String teamId, String teamName, int points, List<PlayerDetails> players) {
        this.teamId = teamId;
        this.teamName = teamName;
        this.points = points;
        this.players = players;
    }

    public String getTeamId() {
        return teamId;
    }

    public String getTeamName() {
        return teamName;
    }

    public int getPoints() {
        return points;
    }

    public List<PlayerDetails> getPlayers() {
        return players;
    }
}