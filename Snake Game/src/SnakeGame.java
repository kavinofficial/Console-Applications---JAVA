import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;

public class SnakeGame {
    int row , col;
    public  int currentRow = 0;
    public  int currentCol = 0;
    public  int prevRow = 0;
    public  int prevCol = 0;
    public  char headPointer = '>';
    public  char[][] board;
    public  Queue<Node> snake = new LinkedList<>();

    public SnakeGame(int row , int col)
    {
        this.row = row;
        this.col = col;
        board = new char[row][col];
    }
    public void start()
    {
        Random random = new Random();
        Node head = new Node(0,0);
        snake.add(head);
        board[0][0] = headPointer;
        board[random.nextInt(0,row)][random.nextInt(0,col)] = 'X';
    }

    public  boolean intersect()
    {
        for(Node node : snake)
        {
            if(node.row == currentRow && node.col == currentCol)
                return true;
        }
        return false;
    }
    public  boolean isValid()
    {
        return currentRow >=0 && currentRow <row && currentCol>=0 && currentCol<col && !intersect();
    }
    public  void move(char choice)
    {
        board[prevRow][prevCol] = '.';
        if(board[currentRow][currentCol] != 'X')
        {
            Node tail = snake.poll();
            board[tail.row][tail.col] = '\0';
        }
        else {
            Random random = new Random();
            int rInt;
            int cInt;
            boolean intersect;
            do {
                rInt = random.nextInt(0, row);
                cInt = random.nextInt(0, col);
                intersect = false;
                for (Node node : snake) {
                    if (node.row == rInt && node.col == cInt || (rInt == currentRow && cInt == currentCol)) {
                        intersect = true;
                        break;
                    }
                }
            } while (intersect);
            board[rInt][cInt] = 'X';
        }
        snake.add(new Node(currentRow,currentCol));
        board[currentRow][currentCol] = (choice == 'W')?'^':(choice == 'D')?'>':(choice == 'S')?'v':'<';
    }
    public  void printBoard()
    {
        for(int i=0 ; i<row ; i++)
        {
            for(int j=0 ; j<col ; j++)
            {
                System.out.print(board[i][j]+" ");
            }
            System.out.println();
        }
    }
}
