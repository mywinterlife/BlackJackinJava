package Participants;

import Enums.ParticipantType;
import ObjectClasses.Deck;
import ObjectClasses.Hand;

public class Participant
{
    public Hand hand;
    public ParticipantType userType;

    public Participant (Hand hand)
    {
        this.hand = hand;
    }


    public void dealHand(Deck draw)
    {
        hand.addCard(draw);
        hand.addCard(draw);
    }


    public void showFullHand()
    {
        System.out.println(userType+"'s hand is:");
        hand.showFullHand();
        hand.showScore(String.valueOf(userType));
    }

    public void showPlayerHand()
    {
        System.out.println("Your current hand is:");
        hand.showFullHand();
        hand.showScore("Player");
    }
}
