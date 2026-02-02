package com.danieltrzaskoma.scoreboard;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.List;
import java.util.Map;

import static com.danieltrzaskoma.scoreboard.Continent.ASIA;
import static com.danieltrzaskoma.scoreboard.Continent.AUSTRALIA;
import static com.danieltrzaskoma.scoreboard.Continent.EUROPE;
import static com.danieltrzaskoma.scoreboard.Continent.NORTH_AM;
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

    @Test
    void shouldRejectUpdateWhenGameNotFound() {
        // given
        final ScoreBoard board = new ScoreBoard();
        board.startGame("Mexico", "Canada");

        // when & then
        assertThrows(IllegalArgumentException.class,
            () -> board.updateScore("Brazil", "Canada", 3, 0));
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

        // when & then
        assertThrows(IllegalArgumentException.class,
            () -> board.finishGame("Brazil", "Canada"));
    }

    @Test
    void shouldSortSummaryByTotalScoreAndRecency() {
        // given
        final ScoreBoard board = new ScoreBoard();
        board.startGame("Mexico", "Canada");
        board.updateScore("Mexico", "Canada", 0, 5);
        board.startGame("Spain", "Brazil");
        board.updateScore("Spain", "Brazil", 10, 2);
        board.startGame("Germany", "France");
        board.updateScore("Germany", "France", 2, 2);
        board.startGame("Uruguay", "Italy");
        board.updateScore("Uruguay", "Italy", 6, 6);
        board.startGame("Argentina", "Australia");
        board.updateScore("Argentina", "Australia", 3, 1);

        // when
        List<String> summary = board.getSummary();

        // then
        List<String> expected = List.of(
            "Uruguay 6 - Italy 6",
            "Spain 10 - Brazil 2",
            "Mexico 0 - Canada 5",
            "Argentina 3 - Australia 1",
            "Germany 2 - France 2"
        );
        assertEquals(expected, summary);
    }


    @Test
    void shouldSortSummaryByGoalsScoreByContinent() {
        // given
        final ScoreBoard board = new ScoreBoard();
        board.startGame("Germany", "Canada");
        board.updateScore("Germany", "Canada", 3, 2);
        board.startGame("Poland", "America");
        board.updateScore("Poland", "America", 3, 3);
        board.startGame("Australia", "France");
        board.updateScore("Australia", "France", 3, 0);
        board.startGame("China", "Italy");
        board.updateScore("China", "Italy", 1, 0);

        // when
        Map<Continent, Integer> summaryByContinent = board.getSummaryByContinent();

        // then
        var expected = Map.of(
            EUROPE, 6,
            NORTH_AM, 5,
            AUSTRALIA, 3,
            ASIA, 1
        );
        assertEquals(expected, summaryByContinent);


    }

}