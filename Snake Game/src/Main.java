import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        SnakeGame snakeGame = new SnakeGame(6,6);
        snakeGame.start();

        while(true)
        {
            snakeGame.printBoard();
            System.out.println("Move snake [W/S/A/D] :");
            char choice = s.next().toUpperCase().charAt(0);
            snakeGame.prevRow = snakeGame.currentRow;
            snakeGame.prevCol = snakeGame.currentCol;

            switch (choice) {
                case 'W':
                    snakeGame.currentRow--;
                    break;
                case 'D':
                    snakeGame.currentCol++;
                    break;
                case 'S':
                    snakeGame.currentRow++;
                    break;
                case 'A':
                    snakeGame.currentCol--;
                    break;
                default:
                    System.out.println("Illegal entry !");
            }
            if(!snakeGame.isValid())
            {
                System.out.println("Game Over !!");
                return;
            }
            snakeGame.move(choice);
        }
    }
}