package com.danieltrzaskoma.scoreboard;

import java.util.ArrayList;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Logger;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static com.danieltrzaskoma.scoreboard.Game.SUMMARY_ORDER;

public class ScoreBoard {
    private static final Logger logger = Logger.getLogger(ScoreBoard.class.getName());
    private final List<Game> games = new ArrayList<>();
    private int sequence = 0;

    public void startGame(final String home, final String away) {
        final Team homeTeam = new Team(home);
        final Team awayTeam = new Team(away);

        validateTeams(homeTeam, awayTeam);
        final Game game = new Game(homeTeam, awayTeam, sequence++);
        games.add(game);
        logger.info(() -> "Game started: " + game.display());
    }

    public void updateScore(final String home, final String away, final int homeScore, final int awayScore) {
        final Game game = findGame(home, away);
        game.updateScore(homeScore, awayScore);
        logger.info(() -> "Score updated: " + game.display());
    }

    public void finishGame(final String home, final String away) {
        final Game game = findGame(home, away);
        games.remove(game);
        logger.info(() -> "Game finished: " + game.display());
    }

    public List<String> getSummary() {
        return games.stream().sorted(SUMMARY_ORDER).map(Game::display).toList();
    }

    public void printSummary() {
        final AtomicInteger counter = new AtomicInteger(1);
        String prettyGames = getSummary().stream()
            .map(string -> counter.getAndIncrement() + ". " + string)
            .collect(Collectors.joining("\n"));

        System.out.println(prettyGames);
    }

    public Map<Continent, Integer> getSummaryByContinent() {
        return games.stream()
            .flatMap(game -> Stream.of(
                Map.entry(game.home.continent(), game.homeScore),
                Map.entry(game.away.continent(), game.awayScore)
            ))
            .collect(Collectors.groupingBy(
                Map.Entry::getKey,
                Collectors.summingInt(Map.Entry::getValue)
            ));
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
