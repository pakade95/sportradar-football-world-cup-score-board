package com.danieltrzaskoma.scoreboard;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ScoreBoardTest {

    @Test
    void shouldStartGameWithInitialScore() {
        // given
        ScoreBoard board = new ScoreBoard();

        // when
        board.startGame("Mexico", "Canada");

        // then
        assertEquals(
            List.of("Mexico 0 - Canada 0"),
            board.getSummary()
        );
    }

    @ParameterizedTest
    @CsvSource({
        "Mexico, Mexico",
        "mexico, MEXICO",
        "Brazil1, Italy",
        "France, 123"})
    void shouldRejectInvalidOrSelfPlayTeams(final String homeTeam, final String awayTeam) {
        // given
        final ScoreBoard board = new ScoreBoard();

        // when & then
        assertThrows(IllegalArgumentException.class, () -> board.startGame(homeTeam, awayTeam));
    }

}