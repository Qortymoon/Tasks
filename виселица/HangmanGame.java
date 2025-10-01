import java.util.HashSet;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;

public class HangmanGame {
    // Список слов для отгадывания
    private static final String[] WORDS = {
        "OBJECT", "COMPUTER", "ALGORITHM", 
        "FUNCTION", "VALUE", "CLASS", 
    };
    
    private static final int MAX_LIVES = 6;
    
    private String secretWord;
    private Set<Character> guessedLetters;
    private Set<Character> incorrectLetters;
    private int lives;
    private boolean gameWon;
    
    public HangmanGame() {
        Random random = new Random();
        secretWord = WORDS[random.nextInt(WORDS.length)];
        guessedLetters = new HashSet<>();
        incorrectLetters = new HashSet<>();
        lives = MAX_LIVES;
        gameWon = false;
    }
    
    private String getDisplayWord() {
        StringBuilder display = new StringBuilder();
        for (char c : secretWord.toCharArray()) {
            if (guessedLetters.contains(c)) {
                display.append(c).append(" ");
            } else {
                display.append("_ ");
            }
        }
        return display.toString().trim();
    }
    
    private void processGuess(char guess) {
        guess = Character.toUpperCase(guess);

        if (guessedLetters.contains(guess) || incorrectLetters.contains(guess)) {
            System.out.println("Вы уже вводили эту букву!");
            return;
        }
        
        if (secretWord.indexOf(guess) >= 0) {
            guessedLetters.add(guess);
            System.out.println("Правильно! Буква '" + guess + "' есть в слове.");

            checkWin();
        } else {
            incorrectLetters.add(guess);
            lives--;
            System.out.println("Неправильно! Буквы '" + guess + "' нет в слове.");
        }
    }
    
    private void checkWin() {
        for (char c : secretWord.toCharArray()) {
            if (!guessedLetters.contains(c)) {
                return;
            }
        }
        gameWon = true;
    }
    
    private void displayHangman() {
        String[] hangmanStages = {
            """
              -----
              |   |
                  |
                  |
                  |
                  |
            =========
            """,
            """
              -----
              |   |
              O   |
                  |
                  |
                  |
            =========
            """,
            """
              -----
              |   |
              O   |
              |   |
                  |
                  |
            =========
            """,
            """
              -----
              |   |
              O   |
             /|   |
                  |
                  |
            =========
            """,
            """
              -----
              |   |
              O   |
             /|\\  |
                  |
                  |
            =========
            """,
            """
              -----
              |   |
              O   |
             /|\\  |
             /    |
                  |
            =========
            """,
            """
              -----
              |   |
              O   |
             /|\\  |
             / \\  |
                  |
            =========
            """
        };
        
        System.out.println(hangmanStages[MAX_LIVES - lives]);
    }
    
    
    public void play() {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Добро пожаловать в игру 'Виселица'!");
        System.out.println("У вас есть " + MAX_LIVES + " жизней, чтобы угадать слово.");
        System.out.println();
        
        while (lives > 0 && !gameWon) {
            
            displayHangman();
            System.out.println("Слово: " + getDisplayWord());
            System.out.println("Осталось жизней: " + lives);
            System.out.println("Неправильные буквы: " + incorrectLetters);
            System.out.print("Введите английскую букву: ");
            
            String input = scanner.nextLine().trim();
            
            if (input.length() != 1) {
                System.out.println("Пожалуйста, введите только одну букву!");
                continue;
            }
            
            char guess = input.charAt(0);
            if (!Character.isLetter(guess)) {
                System.out.println("Пожалуйста, введите букву!");
                continue;
            }
            
            processGuess(guess);
            System.out.println();
        }
        
        
        displayHangman();
        if (gameWon) {
            System.out.println("Поздравляем! Вы выиграли!");
            System.out.println("Загаданное слово: " + secretWord);
        } else {
            System.out.println("Игра окончена! Вы проиграли.");
            System.out.println("Загаданное слово было: " + secretWord);
        }
        
        scanner.close();
    }
    
    public static void main(String[] args) {
        HangmanGame game = new HangmanGame();
        game.play();
    }
}