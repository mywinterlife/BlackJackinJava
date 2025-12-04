package Participants;

import ObjectClasses.Chips;
import ObjectClasses.Deck;
import ObjectClasses.Hand;

import java.util.Scanner;

public class Player extends Participant
{
/*
Class contains:
Properties/fields: bet, playerHand Hand, scanner Scanner()
Method(s): dealPlayerHand ,showPlayerHand , playerOptions
 */


    Chips bet = new Chips(100);

    private final Scanner scanner = new Scanner(System.in);

    //Create new hand object for Player
    Hand playerHand;

    public Player(Hand hand)
    {
        super(hand);
        this.playerHand = super.hand;
    }

    // Take in bet for player
    public void setBet()
    {
        bet.setBet();
    }

    //initialize with values



    //Create player options to hit/stand
    public void playerOptions(Deck draw)
    {
        System.out.println("Would you like to Stand(s) or Hit(h)?");

        String response = scanner.nextLine();
        if (response.contains("h"))
        {
            playerHand.hit(draw, "Player");
            if (playerHand.getScore()>21)
            {
                System.out.println("Your current score is BUST");
            }
            else
            {
                playerOptions(draw);
            }

        }

        // Explore Stand options
        else if (response.contains("s"))
        {
            playerHand.showScore("Player");
        }

        // accept only h/s or go back to player options.
        else
        {
            playerOptions(draw);
        }
    }

}
