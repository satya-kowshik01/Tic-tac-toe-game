import java.util.*;
public class tic_tac_toe {
    public static void main(String[] args) {
        int r = 3;
        int c = 3;
        char board[][] = new char[r][c];

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                board[i][j] = ' ';
            }
        }
        System.out.println("Initial Board:");
        printBoard(board);
        System.out.println("the above is the initial empty board");
        System.out.println("give the names of the players");
        Scanner sc = new Scanner(System.in);
        String player1 = sc.nextLine();
        String player2 = sc.nextLine();
        System.out.println(player1 +"is X and"+ player2+" is O");
System.out.println("the players have make their moves by entering the row and column numbers (0-2) where they want to place their mark.");
System.out.println("Let the game begin!");
System.out.println("All the best to both players!");
        while (!Boardfull(board)) {
            System.out.println(player1+ " turn");
            player1turn(board);
            printBoard(board);
            if (checkWin(board) == 'X') {
                System.out.println(player1 +" wins!");
                return;
            }
            if (Boardfull(board)) {
                System.out.println("The game is a draw!");
                return;
            }

            System.out.println(player2+" turn");
            player2turn(board);
            printBoard(board);
            if (checkWin(board) == 'O') {
                System.out.println(player2+ "wins!");
                return;
            }
            if (Boardfull(board)) {
                System.out.println("The game is a draw!");
                return;
            }
        }
    }
    public static void printBoard(char board[][]) {
        int r = board.length;
        int c = board[0].length;
        System.out.println("-------------");
        for (int i = 0; i < r; i++) {
            System.out.print("| ");
            for (int j = 0; j < c; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println();
            System.out.println("-------------");
        }
    }
    public static boolean Boardfull(char board[][]) {
        int r = board.length;
        int c = board[0].length;
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }
    public static void player1turn(char board[][]) {
        Scanner sk = new Scanner(System.in);
        int r, c;
        while (true) {
            System.out.println("Enter row and column (0-2) for Player 1:");
            r = sk.nextInt();
            c = sk.nextInt();
            if (r >= 0 && r < 3 && c >= 0 && c < 3 && board[r][c] == ' ') {
                board[r][c] = 'X';
                break;
            } else {
                System.out.println("Invalid move. Try again.");
            }
        }
    }
    public static void player2turn(char board[][]) {
        Scanner sk = new Scanner(System.in);
        int r, c;
        while (true) {
            System.out.println("Enter row and column (0-2) for Player 2:");
            r = sk.nextInt();
            c = sc.nextInt();
            if (r >= 0 && r < 3 && c >= 0 && c < 3 && board[r][c] == ' ') {
                board[r][c] = 'O';
                break;
            } else {
                System.out.println("Invalid move. Try again.");
            }
        }
    }
    public static char checkWin(char board[][]) {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] != ' ' && board[i][0] == board[i][1] && board[i][1] == board[i][2])
                return board[i][0];
            if (board[0][i] != ' ' && board[0][i] == board[1][i] && board[1][i] == board[2][i])
                return board[0][i];
        }
        if (board[0][0] != ' ' && board[0][0] == board[1][1] && board[1][1] == board[2][2])
            return board[0][0];
        if (board[0][2] != ' ' && board[0][2] == board[1][1] && board[1][1] == board[2][0])
            return board[0][2];
        return ' ';
    }
}
