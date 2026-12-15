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
}
