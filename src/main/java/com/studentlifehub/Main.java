package com.studentlifehub;
import java.util.Scanner;
// CLI main menu

public class Main {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        String input = "";
        boolean running = true;


        while(running){
            System.out.println("1. Library\n2. Study tracker\n3. Flashcards\n4. Budget\n0. Exit");
            System.out.print("What would you like to do?: ");
            input = scan.nextLine().trim();

            switch (input){
                case "1":
                    System.out.println("Library coming soon!");
                    break;
                case "2":
                    System.out.println("Study tracker coming soon!");
                    break;
                case "3":
                    System.out.println("Flashcards coming soon!");
                    break;
                case "4":
                    System.out.println("Budget coming soon!");
                    break;
                case "0":
                    System.out.println("Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid Input try again!");
                    break;
            }
        }
        scan.close();
    }
}


