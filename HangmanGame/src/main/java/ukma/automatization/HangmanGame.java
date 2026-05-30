package ukma.automatization;
import java.util.*;
import java.io.*;

/**
 * @author Ivan Sosniuk
 */
public class HangmanGame {

    private static final List<String> WORDS = new ArrayList<>();
     private static final List<String> HANGMAN_PICS = new ArrayList<>();

    public static void main(String[] args) {
        loadWords("words.txt");
        loadAsciiArt("hangman.txt");
        final int MAX_ATTEMPTS = HANGMAN_PICS.size() - 1;

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String word = WORDS.get(random.nextInt(MAX_ATTEMPTS));
       char[] guessedWord = new char[word.length()];
        boolean[] usedLetters = new boolean[26];

        Arrays.fill(guessedWord, '_');

        int wrongAttempts = 0;

        System.out.println("Hangman Game Started!");

        while (wrongAttempts < MAX_ATTEMPTS) {

            System.out.println(HANGMAN_PICS.get(wrongAttempts));
            System.out.println("Word: " + String.valueOf(guessedWord));
             System.out.println("Wrong attempts: " + wrongAttempts + "/" + MAX_ATTEMPTS);
            System.out.print("Enter a letter: ");

            String input = scanner.nextLine().toLowerCase();

            if (input.length() != 1 || !Character.isLetter(input.charAt(0))) {
                System.out.println("Invalid input.");
                continue;
            }

            char guess = input.charAt(0);

            if (usedLetters[guess - 'a']) {
                System.out.println("Already used.");
                continue;
            }

            usedLetters[guess - 'a'] = true;

            boolean found = false;

            for (int i = 0; i < word.length(); i++) {
                if (word.charAt(i) == guess) {
                    guessedWord[i] = guess;
                    found = true;
                }
            }

            if (!found) {
                wrongAttempts++;
                System.out.println("Wrong guess!");
            } else {
                System.out.println("Correct!");
            }

            if (String.valueOf(guessedWord).equals(word)) {
                System.out.println("\nYou won!");
                System.out.println("Word: " + word);
                System.out.println(HANGMAN_PICS.get(wrongAttempts));
                scanner.close();
                return;
            }
        }

        System.out.println(HANGMAN_PICS.get(MAX_ATTEMPTS));
        System.out.println("\nGame over! The word was: " + word);

        scanner.close();
    }

    private static void loadWords(String fileName) {
        try (InputStream is = HangmanGame.class.getClassLoader().getResourceAsStream(fileName)) {

            if (is == null) {
                throw new IOException("Resource not found: " + fileName);
            }

            BufferedReader br = new BufferedReader(new InputStreamReader(is));

            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    WORDS.add(line.toLowerCase());
                }
            }

        } catch (IOException e) {
            System.out.println("Failed to load words file: " + e.getMessage());
            System.exit(1);
        }
    }

    private static void loadAsciiArt(String fileName) {
        try (InputStream is = HangmanGame.class.getClassLoader().getResourceAsStream(fileName)) {

            if (is == null) {
                throw new IOException("Resource not found: " + fileName);
            }

            BufferedReader br = new BufferedReader(new InputStreamReader(is));
            StringBuilder current = new StringBuilder();

            String line;
            while ((line = br.readLine()) != null) {
                if (line.equals("---")) {
                    HANGMAN_PICS.add(current.toString());
                    current.setLength(0);
                } else {
                    current.append(line).append("\n");
                }
            }

            if (current.length() > 0) {
                HANGMAN_PICS.add(current.toString());
            }

        } catch (IOException e) {
            System.out.println("Failed to load ASCII art file: " + e.getMessage());
            System.exit(1);
        }
    }
}
