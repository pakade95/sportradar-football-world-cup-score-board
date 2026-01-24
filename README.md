# SPORTRADAR Football World Cup Score Board

The project was created as part of a recruitment project for the SPORTRADAR company.
Main assumptions of the project:

The boards support the following operations:

1. Start a game. When a game starts, it should capture (being initial score 0-0):

a. Home team b. Away Team

2. Finish a game. It will remove a match from the scoreboard.
3. Update score. Receiving the pair score; home team score and away team score
   updates a game score
4. Get a summary of games by total score. Those games with the same total score
   will be returned ordered by the most recently added to our system.

As an example, being the current data in the system:

1. Mexico - Canada: 0 – 5
2. Spain - Brazil: 10 – 2
3. Germany - France: 2 – 2
4. Uruguay - Italy: 6 – 6
5. Argentina - Australia: 3 - 1

The summary would provide with the following information:

1. Uruguay 6 - Italy 6
2. Spain 10 - Brazil 2
3. Mexico 0 - Canada 5
4. Argentina 3 - Australia 1
5. Germany 2 - France 2


# Domain Assumptions 

1. Team cannot participate in more than one match at the same time.
2. Validation of team names - only letters are allowed.
3. Team cannot play against itself.
4. A team cannot score more than 100 goals, a team cannot score a negative number of goals.
5. It was assumed that the team could score fewer goals than before, this is due to domain assumptions - an invalid goal may be recognized at first, but after some time it should be updated and corrected.
6. As an additional assumption, an ordinal number was added to the summary display, determining the order according to the implemented sorting.
7. An additional component has been added to the application - a logger, showing the most important information about the application: start of a new meeting, result updates, end of the game.

# Architecture Decision Record

1. Why was ArrayList chosen as the data structure?

ArrayList was chosen due to the project's requirements. We don't intend to host hundreds of thousands of matches; the maximum number is estimated at several dozen – 48 national teams participate in the FIFA World Cup.There is no performance risk to considering a different data structure.

2. Why is Team a record and Game not?

The score can change during a match; using a record for Game would require the creation of a new object each time the score is updated. This would impact performance.

3. Not creating tests for Game & Team

No tests were created for Game & Test, even though some logical changes take place there. This is a conscious decision. ScoreBoard is a public API, and therefore the decision was made to host the tests there. As the application evolves, tests for individual objects and domains can be moved there.

4. In application, there is findGame function. This function searches for data on ongoing games, both for completion and updates. If a game cannot be found, an IllegalArgumentException is thrown.

# Discussion

1. Initially, I considered using tuples for Team and Score, but I discarded that idea when designing the application. Likewise, creating a separate class for Score doesn't make sense, as the result changes.