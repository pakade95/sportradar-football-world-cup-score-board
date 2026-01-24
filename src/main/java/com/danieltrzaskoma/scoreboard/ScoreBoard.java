package com.danieltrzaskoma.scoreboard;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static com.danieltrzaskoma.scoreboard.Game.SUMMARY_ORDER;

public class ScoreBoard {
    private final List<Game> games = new ArrayList<>();
    private int sequence = 0;

    public void startGame(final String home, final String away) {
        final Team homeTeam = new Team(home);
        final Team awayTeam = new Team(away);

        validateTeams(homeTeam, awayTeam);
        games.add(new Game(homeTeam, awayTeam, sequence++));
    }

    public void updateScore(final String home, final String away, final int homeScore, final int awayScore) {
        findGame(home, away).updateScore(homeScore, awayScore);
    }

    public void finishGame(final String home, final String away) {
        games.remove(findGame(home, away));
    }

    public List<String> getSummary() {
        return games.stream().sorted(SUMMARY_ORDER).map(Game::display).toList();
    }

    public String printSummary() {
        final AtomicInteger counter = new AtomicInteger(1);
        return getSummary().stream()
            .map(string -> counter.getAndIncrement() + ". " + string)
            .collect(Collectors.joining("\n"));
    }

    private void validateTeams(final Team home, final Team away) {
        final boolean alreadyPlaying = games.stream()
            .flatMap(game -> Stream.of(game.home, game.away))
            .anyMatch(team -> team.equals(home) || team.equals(away));

        if (alreadyPlaying) {
            throw new IllegalArgumentException("Team is already playing another game");
        }
    }

    private Game findGame(final String home, final String away) {
        final Team homeTeam = new Team(home);
        final Team awayTeam = new Team(away);

        return games.stream()
            .filter(game -> game.home.equals(homeTeam) && game.away.equals(awayTeam))
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("Game not found"));
    }

}
