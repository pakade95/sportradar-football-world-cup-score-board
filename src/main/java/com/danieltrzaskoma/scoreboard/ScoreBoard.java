package com.danieltrzaskoma.scoreboard;

import java.util.ArrayList;
import java.util.List;

public class ScoreBoard {

    private final List<Game> games = new ArrayList<>();
    private int sequence = 0;

    public void startGame(final String homeTeam, final String awayTeam) {
        games.add(new Game(new Team(homeTeam), new Team(awayTeam), sequence++));
    }

    public List<String> getSummary() {
        return games.stream()
            .map(Game::display)
            .toList();
    }

}
