package dev.jmvillanueva.wordgame;

import java.util.Scanner;

public class App {

    public  static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        boolean startAgain = true;
        int gamesWon = 0;
        int gameOverMatches = 0;

        while (startAgain) {
            String[] words = {"elephant", "pineapple", "dinosaur", "microscope","kangaroo", "volcano", "whispering"};
            WordGuessingName game = new WordGuessingName(words, 4, gamesWon, gameOverMatches);
            game.play();
            gamesWon = game.getGamesWon();
            gameOverMatches = game.getGameOverMatches();

            boolean isValidOption = false;

            while(!isValidOption) {

                System.out.println("Do you want to play again? [Y] Yes or [N] No");
                char userDecision = scanner.nextLine().toLowerCase().charAt(0);

                if (userDecision == 'y') {
                    System.out.println("[New game stared] Track you results reached:");
                    game.getResults();
                    isValidOption = true;
                } else if (userDecision == 'n') {
                    System.out.println("Thanks for playing! Come back soon!");
                    System.out.println("[Game ended] Track you results reached:");
                    game.getResults();
                    startAgain = false;
                    isValidOption = true;
                } else {
                    System.out.println("Please select a right option. Try again y/n");
                }
            }

        }

    }
}
