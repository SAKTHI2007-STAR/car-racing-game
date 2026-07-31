package com.example;

/**
 * Hello world!
 *
 */
import java.util.Random;
import java.util.Scanner;

public class CarRacingGame {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int roadWidth = 3;
        int playerPos = 1; // Start in the middle lane
        int obstaclePos = random.nextInt(roadWidth);
        int score = 0;

        while (true) {

            // Clear screen (prints blank lines)
            for (int i = 0; i < 20; i++) {
                System.out.println();
            }

            System.out.println("================================");
            System.out.println("        CAR RACING GAME");
            System.out.println("================================");
            System.out.println("Score : " + score);
            System.out.println("Controls: A = Left | D = Right | Q = Quit");
            System.out.println();

            // Display obstacle row
            for (int lane = 0; lane < roadWidth; lane++) {
                if (lane == obstaclePos)
                    System.out.print("[X]");
                else
                    System.out.print("[ ]");
            }

            System.out.println();

            // Display player row
            for (int lane = 0; lane < roadWidth; lane++) {
                if (lane == playerPos)
                    System.out.print("[C]");
                else
                    System.out.print("[ ]");
            }

            System.out.println();
            System.out.print("\nMove: ");

            char move = scanner.next().toUpperCase().charAt(0);

            if (move == 'Q') {
                System.out.println("\nGame Over!");
                break;
            } else if (move == 'A' && playerPos > 0) {
                playerPos--;
            } else if (move == 'D' && playerPos < roadWidth - 1) {
                playerPos++;
            }

            // Collision detection
            if (playerPos == obstaclePos) {
                System.out.println("\n💥 Crash! You Lost.");
                System.out.println("Final Score: " + score);
                break;
            }

            score++;

            // Generate a new obstacle
            obstaclePos = random.nextInt(roadWidth);
        }

        scanner.close();
    }
}