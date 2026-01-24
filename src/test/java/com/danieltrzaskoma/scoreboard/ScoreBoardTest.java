package com.danieltrzaskoma.scoreboard;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ScoreBoardTest {

    @Test
    void shouldStartGameWithInitialScore() {
        ScoreBoard board = new ScoreBoard();

        board.startGame("Mexico", "Canada");

        assertEquals(
            List.of("Mexico 0 - Canada 0"),
            board.getSummary()
        );
    }

}