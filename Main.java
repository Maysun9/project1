package org.example;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.Random;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // System.out.println("enter ur position");
        //int game1= input.nextInt();
        System.out.println("1 for one round and 3 for 3 rounds 0 for exit game");
        int option = input.nextInt();
        Random rand = new Random();
        // char[][] board = new char[3][3];
        try {
            if (option == 0) {
                System.out.println("Game Ended");
                return;
            }
            int rounds = option;
            int playerscore = 0;
            int comscore = 0;
            for (int r = 0; r <= rounds; r++) {
                System.out.println("round " + r);
                char[][] board = createBoard();
                int result = playGame(board, input, rand);
                if (result == 1) playerscore++;
                else if (result == 2) comscore++;
            }
            System.out.println("Player Score: " + playerscore);
            System.out.println("Computer Score: " + comscore);
        } catch (InputMismatchException e) {
            System.out.println(e.getMessage());
        }
    }
    //for board
    public static char[][] createBoard() {
        char[][] board = {
                {' ', ' ', ' '},
                {' ', ' ', ' '},
                {' ', ' ', ' '}
        };
        for (int i = 0; i < 3; i++) {
            System.out.println(board[i][0] + " | " + board[i][1] + " | " + board[i][2]);
            System.out.println("---------");
        }
        return board;
    }
    public static int playGame(char[][] board, Scanner input, Random rand) {

        while (true) {

            System.out.println("Enter row and column:");
            int row = input.nextInt();
            int col = input.nextInt();

            if (!valid(board, row, col)) {
                System.out.println("Invalid, try again");
                continue;
            }

            board[row][col] = 'X';
            int r, c;
            do {
                r = rand.nextInt(3);
                c = rand.nextInt(3);
            } while (!valid(board, r, c));

            board[r][c] = 'O';
            if (board[0][0] == 'X' && board[0][1] == 'X' && board[0][2] == 'X')
                return 1;

            if (board[0][0] == 'O' && board[0][1] == 'O' && board[0][2] == 'O')
                return 2;
            if (full(board)) return 0;
        }
    }

    public static boolean valid(char[][] board, int row, int col) {
        return row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == ' ';
    }

    public static boolean full(char[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ')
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