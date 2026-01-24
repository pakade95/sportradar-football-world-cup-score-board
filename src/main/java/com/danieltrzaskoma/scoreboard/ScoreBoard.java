package com.danieltrzaskoma.scoreboard;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class ScoreBoard {

    private final List<Game> games = new ArrayList<>();
    private int sequence = 0;

    public void startGame(final String home, final String away) {
        final Team homeTeam = new Team(home);
        final Team awayTeam = new Team(away);

        validateTeams(homeTeam, awayTeam);
        games.add(new Game(homeTeam, awayTeam, sequence++));
    }

    private void validateTeams(final Team home, final Team away) {
        final boolean alreadyPlaying = games.stream()
            .flatMap(game -> Stream.of(game.home, game.away))
            .anyMatch(team -> team.equals(home) || team.equals(away));

        if (alreadyPlaying) {
            throw new IllegalArgumentException("Team is already playing another game");
        }
    }

    public List<String> getSummary() {
        return games.stream()
            .map(Game::display)
            .toList();
    }

}
