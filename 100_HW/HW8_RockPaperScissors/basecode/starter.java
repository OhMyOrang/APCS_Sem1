/*
 *	Author:Evan Fullerton
 *  Date:10/17
 *	Collaborator(s):
*/

import java.util.Scanner;

class starter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String play = "";
        int dontevenknow = 0;
        while(true) {
            System.out.println("wanna play computer? (yes, no, done)");
            play = sc.nextLine();
            if (play.equals("yes")) {
                System.out.println(whowins(uplay(), compuplay()));
            } else if (play.equals("no")) {
                System.out.println("how many times computer play itself?");
                dontevenknow = sc.nextInt();
                sc.nextLine();
                whowinscompu(dontevenknow);
            } else if (play.equals("done")) {
                System.out.print("bye bye");
                break;
            } else {
                System.out.println("what");
            }
        }
    }
    public static int compuplay() {
        int compuchoice = (int)(Math.random()*3+1);
        // System.out.print(compuchoice);
        return compuchoice;
    }
    public static int userplay(String choice) {
        if (choice.equals("rock")) {
            return 1;
        } else if (choice.equals("paper")) {
            return 2;
        } else if (choice.equals("scissors")) {
            return 3;
        } else {
            return 0;
        }
    }
    public static int uplay() {
        Scanner sc = new Scanner(System.in);
        String choice = "";
        int choicedigi = 0;
        while (true) {
            System.out.println("enter  rock / paper / scissors: ");
            choice = sc.nextLine();
            choicedigi = userplay(choice);
            if (choicedigi == 0){
                System.out.println("what");
            } else {
                break;
            }
        }
        return choicedigi;
    }
    public static String whowins(int user, int compu) {
        if (user == compu) {
            return"tie";
        } else if (user == compu+1) {
            return"you won";
        } else if (user == 1 && compu == 3) {
            return"you won";
        } else {
            return"you lost";
        }
    }
    public static void whowinscompu(int times) {
        String game = "";
        int win1 = 0;
        int win2 = 0;
        int ties = 0;
        while (times !=0) {
            game = whowins(compuplay(), compuplay());
            if (game.equals("tie")) {
                ties ++;
            } else if (game.equals("you won")) {
                win1 ++;
            } else if (game.equals("you lost")) {
                win2 ++;
            }
            times --;
        }
        System.out.println("player 1 wins: " + win1 + "\n" + "player 2 wins: " + win2 + "\n" + "ties: " + ties);
    }
}
