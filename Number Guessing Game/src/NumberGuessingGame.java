import javax.swing.JOptionPane;
import java.util.Random;

public class NumberGuessingGame {
	private static final int DEFAULT_MIN = 1;
	private static final int DEFAULT_MAX = 100;
	private static final int DEFAULT_ATTEMPT_LIMIT = 7;
	private static final int DEFAULT_ROUNDS = 3;

	public static void main(String[] args) {
		while (true) {
			GameConfig config = getGameConfig();
			if (config == null) {
				// User cancelled during config
				return;
			}

			int totalScore = 0;
			StringBuilder summary = new StringBuilder();
			summary.append("Game Summary\n");
			summary.append("Range: ").append(config.min).append(" to ").append(config.max).append("\n");
			summary.append("Attempt limit per round: ").append(config.attemptLimit).append("\n");
			summary.append("Rounds: ").append(config.rounds).append("\n\n");

			for (int roundIndex = 1; roundIndex <= config.rounds; roundIndex++) {
				RoundResult result = playSingleRound(roundIndex, config);
				totalScore += result.scoreEarned;

				summary.append("Round ").append(roundIndex).append(": ");
				if (result.guessedCorrectly) {
					summary.append("Correct in ").append(result.attemptsUsed).append(result.attemptsUsed == 1 ? " attempt" : " attempts");
					summary.append(". Target was ").append(result.targetNumber).append(". ");
					summary.append("Score +").append(result.scoreEarned).append("\n");
				} else {
					summary.append("Not guessed. Target was ").append(result.targetNumber).append(". ");
					summary.append("Score +0\n");
				}
			}

			summary.append("\nTotal Score: ").append(totalScore).append("\n");
			JOptionPane.showMessageDialog(null, summary.toString(), "Guess the Number - Results", JOptionPane.INFORMATION_MESSAGE);

			int again = JOptionPane.showConfirmDialog(null, "Play again with new settings?", "Play Again", JOptionPane.YES_NO_OPTION);
			if (again != JOptionPane.YES_OPTION) {
				break;
			}
		}
	}

	private static RoundResult playSingleRound(int roundIndex, GameConfig config) {
		Random random = new Random();
		int target = config.min + random.nextInt(config.max - config.min + 1);
		int remainingAttempts = config.attemptLimit;
		int attemptsUsed = 0;
		boolean guessed = false;

		while (remainingAttempts > 0) {
			String prompt = buildPrompt(roundIndex, config, remainingAttempts);
			String input = JOptionPane.showInputDialog(null, prompt, "Round " + roundIndex, JOptionPane.QUESTION_MESSAGE);

			if (input == null) {
				// Treat cancel as aborting the round
				break;
			}

			Integer guess = tryParseInt(input.trim());
			if (guess == null) {
				JOptionPane.showMessageDialog(null, "Please enter a valid integer.", "Invalid Input", JOptionPane.WARNING_MESSAGE);
				continue;
			}

			if (guess < config.min || guess > config.max) {
				JOptionPane.showMessageDialog(null, "Please enter a number between " + config.min + " and " + config.max + ".", "Out of Range", JOptionPane.WARNING_MESSAGE);
				continue;
			}

			attemptsUsed++;
			remainingAttempts--;

			if (guess == target) {
				guessed = true;
				JOptionPane.showMessageDialog(null, "Correct! You guessed it in " + attemptsUsed + (attemptsUsed == 1 ? " attempt." : " attempts."), "Correct", JOptionPane.INFORMATION_MESSAGE);
				break;
			} else if (guess < target) {
				JOptionPane.showMessageDialog(null, "Too low!", "Try Again", JOptionPane.INFORMATION_MESSAGE);
			} else {
				JOptionPane.showMessageDialog(null, "Too high!", "Try Again", JOptionPane.INFORMATION_MESSAGE);
			}
		}

		int score = computeScore(guessed, attemptsUsed, config.attemptLimit);
		return new RoundResult(target, guessed, attemptsUsed, score);
	}

	private static int computeScore(boolean guessed, int attemptsUsed, int attemptLimit) {
		if (!guessed) return 0;
		int base = 100;
		int perUnusedAttempt = 10;
		int unused = Math.max(0, attemptLimit - attemptsUsed);
		int score = base + (unused * perUnusedAttempt);
		if (attemptsUsed == 1) {
			// First-try bonus
			score += 50;
		}
		return score;
	}

	private static String buildPrompt(int roundIndex, GameConfig config, int remainingAttempts) {
		StringBuilder sb = new StringBuilder();
		sb.append("Round ").append(roundIndex).append(" / ").append(config.rounds).append("\n");
		sb.append("Guess a number between ").append(config.min).append(" and ").append(config.max).append(".\n");
		sb.append("Attempts left: ").append(remainingAttempts);
		return sb.toString();
	}

	private static GameConfig getGameConfig() {
		Integer min = promptForIntegerWithDefault("Enter minimum value (default: " + DEFAULT_MIN + ")", DEFAULT_MIN);
		if (min == null) return null;

		Integer max = promptForIntegerWithDefault("Enter maximum value (default: " + DEFAULT_MAX + ")", DEFAULT_MAX);
		if (max == null) return null;

		if (max < min) {
			JOptionPane.showMessageDialog(null, "Maximum must be greater than or equal to minimum.", "Invalid Range", JOptionPane.ERROR_MESSAGE);
			return null;
		}

		Integer attemptLimit = promptForIntegerWithDefault("Enter attempt limit per round (default: " + DEFAULT_ATTEMPT_LIMIT + ")", DEFAULT_ATTEMPT_LIMIT);
		if (attemptLimit == null) return null;
		if (attemptLimit <= 0) {
			JOptionPane.showMessageDialog(null, "Attempt limit must be positive.", "Invalid Attempts", JOptionPane.ERROR_MESSAGE);
			return null;
		}

		Integer rounds = promptForIntegerWithDefault("Enter number of rounds (default: " + DEFAULT_ROUNDS + ")", DEFAULT_ROUNDS);
		if (rounds == null) return null;
		if (rounds <= 0) {
			JOptionPane.showMessageDialog(null, "Number of rounds must be positive.", "Invalid Rounds", JOptionPane.ERROR_MESSAGE);
			return null;
		}

		GameConfig cfg = new GameConfig();
		cfg.min = min;
		cfg.max = max;
		cfg.attemptLimit = attemptLimit;
		cfg.rounds = rounds;
		return cfg;
	}

	private static Integer promptForIntegerWithDefault(String message, int defaultValue) {
		String input = JOptionPane.showInputDialog(null, message, String.valueOf(defaultValue));
		if (input == null) {
			return null; // cancelled
		}
		input = input.trim();
		if (input.isEmpty()) {
			return defaultValue;
		}
		Integer value = tryParseInt(input);
		if (value == null) {
			JOptionPane.showMessageDialog(null, "Invalid number. Using default: " + defaultValue, "Invalid Input", JOptionPane.WARNING_MESSAGE);
			return defaultValue;
		}
		return value;
	}

	private static Integer tryParseInt(String s) {
		try {
			return Integer.parseInt(s);
		} catch (NumberFormatException e) {
			return null;
		}
	}

	private static class GameConfig {
		int min;
		int max;
		int attemptLimit;
		int rounds;
	}

	private static class RoundResult {
		final int targetNumber;
		final boolean guessedCorrectly;
		final int attemptsUsed;
		final int scoreEarned;

		RoundResult(int targetNumber, boolean guessedCorrectly, int attemptsUsed, int scoreEarned) {
			this.targetNumber = targetNumber;
			this.guessedCorrectly = guessedCorrectly;
			this.attemptsUsed = attemptsUsed;
			this.scoreEarned = scoreEarned;
		}
	}
}

