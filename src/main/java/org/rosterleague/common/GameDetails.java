package org.rosterleague.common;

public class GameDetails {
   private String teamAName;
    private String teamBName;
    private int pointsA;
    private int pointsB;
    private int scoreA;
    private int scoreB;

    public GameDetails(String teamAName, String teamBName, int pointsA, int pointsB, int scoreA, int scoreB) {
        this.teamAName = teamAName;
        this.teamBName = teamBName;
        this.pointsA = pointsA;
        this.pointsB = pointsB;
        this.scoreA = scoreA;
        this.scoreB = scoreB;
    }

    public String getTeamAName() {
        return teamAName;
    }

    public String getTeamBName() {
        return teamBName;
    }

    public int getPointsA() {
        return pointsA;
    }

    public int getPointsB() {
        return pointsB;
    }

    public int getScoreA() {
        return scoreA;
    }

    public int getScoreB() {
        return scoreB;
    }

    @Override
    public String toString() {
        return "\"" + teamAName + "\":" + pointsA
                + " - \"" + teamBName + "\":" + pointsB
                + " - " + scoreA + ":" + scoreB;
    }
}
