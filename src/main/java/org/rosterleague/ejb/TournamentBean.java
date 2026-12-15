package org.rosterleague.ejb;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.rosterleague.common.GameDetails;
import org.rosterleague.entities.Game;
import org.rosterleague.entities.League;
import org.rosterleague.entities.Team;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

import java.util.HashMap;
import java.util.Map;
import jakarta.persistence.TypedQuery;
import org.rosterleague.common.PlayerDetails;
import org.rosterleague.common.StandingDetails;
import org.rosterleague.entities.Player;

@Stateless
public class TournamentBean {
    @PersistenceContext
    private EntityManager em;

    public List<GameDetails> playLeagueMatches(String leagueId, List<String> teamIds) {
        League league = em.find(League.class, leagueId);
        List<GameDetails> results = new ArrayList<>();

        for(int i=0; i< teamIds.size(); i++){
            for(int j=i+1; j < teamIds.size(); j++){
                Team teamA = em.find(Team.class, teamIds.get(i));
                Team teamB = em.find(Team.class, teamIds.get(j));

                int scoreA = ThreadLocalRandom.current().nextInt(0,6);
                int scoreB = ThreadLocalRandom.current().nextInt(0,6);

                Game game = new Game(league, teamA, teamB,scoreA, scoreB);
                em.persist(game);
                results.add(new GameDetails(teamA.getName(), teamB.getName(),game.getPointsA(),game.getPointsB(), scoreA,scoreB));
            }
        }
        return results;
    }

    public List<StandingDetails> calculateStandingsAndReward(String leagueId, List<String> teamIds) {
        TypedQuery<Game> query = em.createQuery(
                "SELECT g FROM Game g WHERE g.league.id = :leagueId", Game.class);
        query.setParameter("leagueId", leagueId);
        List<Game> games = query.getResultList();

        // 1. Adunam punctele fiecarei echipe din meciurile ligii
        Map<String, Integer> pointsMap = new HashMap<>();
        for (String teamId : teamIds) {
            pointsMap.put(teamId, 0);
        }
        for (Game g : games) {
            String idA = g.getTeamA().getId();
            String idB = g.getTeamB().getId();
            pointsMap.put(idA, pointsMap.getOrDefault(idA, 0) + g.getPointsA());
            pointsMap.put(idB, pointsMap.getOrDefault(idB, 0) + g.getPointsB());
        }

        // 2. Sortam echipele descrescator dupa puncte
        List<String> sortedTeamIds = new ArrayList<>(teamIds);
        sortedTeamIds.sort((a, b) -> Integer.compare(pointsMap.get(b), pointsMap.get(a)));

        // 3. Bonusuri de salariu pentru primele 3 echipe (+30000, +20000, +10000)
        double[] bonuses = {30000, 20000, 10000};
        for (int i = 0; i < Math.min(3, sortedTeamIds.size()); i++) {
            Team team = em.find(Team.class, sortedTeamIds.get(i));
            for (Player player : team.getPlayers()) {
                player.setSalary(player.getSalary() + bonuses[i]);
            }
        }

        // 4. Construim lista de StandingDetails cu noile salarii
        List<StandingDetails> standings = new ArrayList<>();
        for (String teamId : sortedTeamIds) {
            Team team = em.find(Team.class, teamId);
            List<PlayerDetails> playerDetailsList = new ArrayList<>();
            for (Player player : team.getPlayers()) {
                playerDetailsList.add(new PlayerDetails(
                        player.getId(), player.getName(), player.getPosition(), player.getSalary()
                ));
            }
            standings.add(new StandingDetails(
                    team.getId(), team.getName(), pointsMap.get(teamId), playerDetailsList
            ));
        }

        return standings;
    }
}
