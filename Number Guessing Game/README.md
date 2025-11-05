# Guess the Number (Java, Swing Dialogs)

A fun and easy Java project where the computer picks a number and you try to guess it. The game uses dialog boxes for all input/output and supports:

- Range selection (default 1–100)
- Attempt limits per round (default 7)
- Multiple rounds (default 3)
- Scoring: base points for correct guesses, bonus for unused attempts, and a first-try bonus

## How to Run

1. Ensure you have Java (JDK 8+). Verify with:

```bash
java -version
javac -version
```

2. Compile:

```bash
javac -d out src\\NumberGuessingGame.java
```

3. Run:

```bash
java -cp out NumberGuessingGame
```

## Gameplay Rules

- The system randomly chooses a number in your chosen range.
- You guess using the input dialog. Feedback is provided: too high / too low / correct.
- Each round ends when you guess correctly or you exhaust attempts.
- Score per round:
  - 100 points for a correct guess
  - +10 points per unused attempt
  - +50 points bonus if guessed on the first try
  - 0 points if not guessed
- A summary of all rounds and your total score is shown at the end.

## Customization

On game start, you can customize:
- Minimum and maximum values
- Attempt limit per round
- Number of rounds

Canceling any setup dialog exits the game.

