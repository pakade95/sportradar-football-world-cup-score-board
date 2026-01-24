package com.danieltrzaskoma.scoreboard;

import java.util.ArrayList;
import java.util.List;

public class ScoreBoard {

    private final List<String> games = new ArrayList<>();

    public void startGame(String home, String away) {
        games.add(home + " 0 - " + away + " 0");
    }

    public List<String> getSummary() {
        return new ArrayList<>(games);
    }

}
