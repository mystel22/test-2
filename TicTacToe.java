
    import java.util.Scanner;

    public class TicTacToe {
        static char[][] board = {
            {' ', ' ', ' '},
            {' ', ' ', ' '},
            {' ', ' ', ' '}
        };
    
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            char currentPlayer = 'X';
            boolean gameEnded = false;
    
            System.out.println("Welcome to Tic Tac Toe!");
            printBoard();
    
            while (!gameEnded) {
                System.out.println("Player " + currentPlayer + "'s turn:");
                int row, col;
    
                while (true) {
                    System.out.print("Enter row (0, 1, or 2): ");
                    row = scanner.nextInt();
                    System.out.print("Enter column (0, 1, or 2): ");
                    col = scanner.nextInt();
    
                    if (row < 0 || row > 2 || col < 0 || col > 2) {
                        System.out.println("Invalid position. Try again.");
                    } else if (board[row][col] != ' ') {
                        System.out.println("Cell already taken. Try again.");
                    } else {
                        break;
                    }
                }
    
                board[row][col] = currentPlayer;
                printBoard();
    
                if (checkWin(currentPlayer)) {
                    System.out.println("Player " + currentPlayer + " wins!");
                    gameEnded = true;
                } else if (isBoardFull()) {
                    System.out.println("It's a tie!");
                    gameEnded = true;
                } else {
                    currentPlayer = (currentPlayer == 'X') ? 'O' : 'X'; // switch player
                }
            }
    
            scanner.close();
        }
    
        public static void printBoard() {
            System.out.println("-------------");
            for (int i = 0; i < 3; i++) {
                System.out.print("| ");
                for (int j = 0; j < 3; j++) {
                    System.out.print(board[i][j] + " | ");
                }
                System.out.println("\n-------------");
            }
        }
    
        public static boolean checkWin(char player) {
            // Check rows, columns, and diagonals
            for (int i = 0; i < 3; i++)
                if (board[i][0] == player && board[i][1] == player && board[i][2] == player)
                    return true;
    
            for (int j = 0; j < 3; j++)
                if (board[0][j] == player && board[1][j] == player && board[2][j] == player)
                    return true;
    
            if (board[0][0] == player && board[1][1] == player && board[2][2] == player)
                return true;
    
            if (board[0][2] == player && board[1][1] == player && board[2][0] == player)
                return true;
    
            return false;
        }
    
        public static boolean isBoardFull() {
            for (int i = 0; i < 3; i++)
                for (int j = 0; j < 3; j++)
                    if (board[i][j] == ' ')
                        return false;
            return true;
        }
    }
