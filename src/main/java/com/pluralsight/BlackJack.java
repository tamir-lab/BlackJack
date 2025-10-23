package com.pluralsight;

import java.util.Scanner;

public class BlackJack {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the name of the first player:");
        String player1 = scanner.nextLine();
        System.out.println("Enter the name of the second player:");
        String player2 = scanner.nextLine();
        scanner.close();


        Deck deck = new Deck();
        Hand hand1 = new Hand();
        Hand hand2 = new Hand();

        deck.shuffle();


        hand1.deal(deck.deal());
        hand1.deal(deck.deal());

        hand2.deal(deck.deal());
        hand2.deal(deck.deal());

        System.out.println(player1);
        hand1.print();
        System.out.println(player2);
        hand2.print();



        if(hand1.getValue() <= 21 && hand2.getValue() <= 21) {
            String playerWins = hand1.getValue()> hand2.getValue()? player1:player2;
            System.out.println("The winner is " + playerWins);
        } else if (hand1.getValue()>21 && hand2.getValue()>21) {
            System.out.println("No winners");
        } else if (hand1.getValue()>21 && hand2.getValue()<=21) {
            System.out.println("Winner is " + player2);
        } else if (hand2.getValue() >21 && hand1.getValue()<=21) {
            System.out.println("winner is" + player1);
        }

    }
}
