package dev.jmvillanueva.wordgame;

import java.util.Random;
import java.util.Scanner;

public class WordGuessingName {
    private final String wordToGuess;
    private final char[] guessedLetters;
    private int attempts;
    private int gamesWon;
    private int gameOverMatches;

    public WordGuessingName(String[] wordsList, int maxAttempts, int gamesWon, int gameOverMatches) {
        Random rand = new Random();
        this.wordToGuess = wordsList[rand.nextInt(wordsList.length)];
        this.guessedLetters = new char[this.wordToGuess.length()];
        for (int i = 0; i < guessedLetters.length; i++){
            this.guessedLetters[i] = '_';
        }
        this.attempts = maxAttempts;
        this.gamesWon = gamesWon;
        this.gameOverMatches = gameOverMatches;
    }

    public void play() {

        Scanner scanner = new Scanner(System.in);
        boolean isUserWinner = false;

        while (attempts > 0 && !isUserWinner) {

            displayState();

            System.out.println("\nYou have " + attempts + " attempts left.");
            System.out.print("Guess a letter: ");

            char guessLetter = scanner.nextLine().toLowerCase().charAt(0);

            if (processGuess(guessLetter)){
                System.out.println("[Great] That was correct!\n");

                if (new String(guessedLetters).equals(wordToGuess)){
                    System.out.println("\n[Congrats!] You have guessed the word! You win!");
                    this.gamesWon++;
                    isUserWinner = true;
                }
            }
            else {
                System.out.println("[X] That guess was incorrect!\n");
                attempts--;
            }

        }

        if (!isUserWinner) {
            System.out.println("\n[Game Over] You are out of guesses. You lose!");
            this.gameOverMatches++;
        }
    }

    private boolean processGuess(char letter) {
        boolean isLetterFound = false;
        for (int i = 0; i < wordToGuess.length(); i++){
            if (wordToGuess.charAt(i) == letter) {
                guessedLetters[i] = letter;
                isLetterFound = true;
            }
        }
        return isLetterFound;
    }

    private void displayState() {
        System.out.println("Guessed Letters: " + new String(guessedLetters));
    }

    public int getGamesWon() {
        return gamesWon;
    }

    public int getGameOverMatches() {
        return gameOverMatches;
    }

    public void getResults() {
        System.out.println(" > Games Won: " + getGamesWon() );
        System.out.println(" > Games Over: " + getGameOverMatches());
    }

}
