package com.danieltrzaskoma.scoreboard;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ScoreBoardTest {

    @Test
    void shouldStartGameWithInitialScore() {
        // given
        ScoreBoard board = new ScoreBoard();

        // when
        board.startGame("Mexico", "Canada");

        // then
        assertEquals(List.of("Mexico 0 - Canada 0"), board.getSummary());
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

    @ParameterizedTest
    @CsvSource({
        "Mexico, Canada, MEXICO, Brazil",
        "Spain, Brazil, spain, Italy"
    })
    void shouldNotAllowTeamAlreadyPlaying(final String homeTeam1, final String awayTeam1,
                                          final String homeTeam2, final String awayTeam2) {
        // given
        final ScoreBoard board = new ScoreBoard();
        board.startGame(homeTeam1, awayTeam1);

        // when & then
        assertThrows(IllegalArgumentException.class,
            () -> board.startGame(homeTeam2, awayTeam2));
    }

    @Test
    void shouldUpdateScore() {
        // given
        final ScoreBoard board = new ScoreBoard();
        board.startGame("Mexico", "Canada");

        // when
        board.updateScore("Mexico", "Canada", 1, 2);

        // then
        assertEquals("Mexico 1 - Canada 2", board.getSummary().getFirst());
    }

    @ParameterizedTest
    @CsvSource({
        "-1,0",
        "0,-5",
        "101,0",
        "0,102",
        "150,200"
    })
    void shouldRejectInvalidScores(final int homeScore, final int awayScore) {
        // given
        final ScoreBoard board = new ScoreBoard();
        board.startGame("Mexico", "Canada");

        // when & then
        assertThrows(IllegalArgumentException.class,
            () -> board.updateScore("Mexico", "Canada", homeScore, awayScore));
    }

    @Test
    void shouldRemoveGameWhenFinished() {
        // given
        final ScoreBoard board = new ScoreBoard();
        board.startGame("Mexico", "Canada");

        // when
        board.finishGame("Mexico", "Canada");

        // then
        assertTrue(board.getSummary().isEmpty());
    }

    @Test
    void shouldRejectFinishOperationWhenGameNotFound() {
        // given
        final ScoreBoard board = new ScoreBoard();
        board.startGame("Mexico", "Canada");

        // when & them
        assertThrows(IllegalArgumentException.class,
            () -> board.finishGame("Brazil", "Canada"));
    }

}