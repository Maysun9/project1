package org.example;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.Random;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // System.out.println("enter ur position");
        Random rand = new Random();
        System.out.println("1 for one round and 3 for 3 rounds 0 for exit game");
        int option = input.nextInt();
        try {
            if (option == 0) {
                System.out.println("Game Ended");
                return;
            }
            int rounds = option;
            int playerscore = 0;
            int comscore = 0;

            for (int r = 1; r <= rounds; r++) {
                System.out.println("Round " + r);

                char[][] board = createBoard();

                int result = playGame(board, input, rand);

                if (result == 1) playerscore++;
                else if (result == 2) comscore++;
            }

            System.out.println("Player Score: " + playerscore);
            System.out.println("Computer Score: " + comscore);

        } catch (InputMismatchException e) {
            System.out.println("Invalid input");
        }
    }
    public static char[][] createBoard() {
        char[][] board = {
                {'1', '2', '3'},
                {'4', '5', '6'},
                {'7', '8', '9'}
        };
        printBoard(board);
        return board;
    }
    public static void printBoard(char[][] board) {
        for (int i = 0; i < 3; i++) {
            System.out.println(board[i][0] + " | " + board[i][1] + " | " + board[i][2]);
            System.out.println("---------");
        }
    }
    public static int playGame(char[][] board, Scanner input, Random rand) {

        while (true) {
            System.out.println("Choose position (1-9):");
            int pos = input.nextInt();

            int row = (pos - 1) / 3;
            int col = (pos - 1) % 3;

            if (!valid(board, row, col)) {
                System.out.println("Invalid, try again");
                continue;
            }
            board[row][col] = 'X';
            printBoard(board);

            if (checkWin(board, 'X')) {
                System.out.println("Player Wins!");
                return 1;
            }
            int r, c;
            do {
                r = rand.nextInt(3);
                c = rand.nextInt(3);
            } while (!valid(board, r, c));

            board[r][c] = 'O';

            System.out.println("Computer played:");
            printBoard(board);

            if (checkWin(board, 'O')) {
                System.out.println("Computer Wins!");
                return 2;
            }
            if (full(board)) {
                System.out.println("Draw!");
                return 0;
            }
        }
    }
    public static boolean checkWin(char[][] board, char player) {

        for (int i = 0; i < 3; i++) {
            if (board[i][0] == player && board[i][1] == player && board[i][2] == player)
                return true;
        }
        for (int i = 0; i < 3; i++) {
            if (board[0][i] == player && board[1][i] == player && board[2][i] == player)
                return true;
        }
        if (board[0][0] == player && board[1][1] == player && board[2][2] == player)
            return true;

        if (board[0][2] == player && board[1][1] == player && board[2][0] == player)
            return true;

        return false;
    }
    public static boolean valid(char[][] board, int row, int col) {
        return row >= 0 && row < 3 &&
                col >= 0 && col < 3 &&
                board[row][col] != 'X' &&
                board[row][col] != 'O';
    }
    public static boolean full(char[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] != 'X' && board[i][j] != 'O')
                    return false;
            }
        }
        return true;
    }
}

//        try {
//        while (true) {
//            int num= input.nextInt();
//            if(option==1){
//                System.out.println("start the game for just one round");
//                int stop = input.nextInt();
//                if(stop==0){
//                     System.out.println(" end game");
//                     break;
//                }
//
//            } else if (option==3) {
//                System.out.println(" three round");
//                int stop = input.nextInt();
//                if (stop==0){
//                System.out.println(" end game");
//                    break;
//                }
//            } else if (option ==0){
//                System.out.println(" end game");
//                break;
//            }
//        }
//            }catch(InputMismatchException e){
//            System.out.println(e.getMessage());
//        }
