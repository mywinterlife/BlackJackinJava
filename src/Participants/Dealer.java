package Participants;

import ObjectClasses.Deck;
import ObjectClasses.Hand;

public class Dealer extends Participant
{
/*
Class contains:
Properties/fields: dealerHand
Method(s): dealDealerHand via super, showInitialDealerHand ,showDealerHand
 */
    //Create dealer hand object (empty)
    Hand dealerHand;

    public Dealer(Hand hand)
    {
        super(hand);
        dealerHand = hand;
    }




    //Show and print dealers hand with the second card face down
    //Options here...Create method in hand class to call, or could I add a faceup/facedown bool in card....
    public void showInitialDealerHand()
    {
        System.out.println("The Dealers hand shows:");
        dealerHand.showInitialDealerHand();
        System.out.println("The Dealers second card is face down: \n" );
        System.out.println(); //LineBreak


    }


    public void playDealerHand(Deck draw)
    {
        showFullHand();
        dealerHand.showScore("Dealer's");
        dealerHitConditions(draw);
    }


    public void dealerHitConditions(Deck draw)
    {
        dealerHand.getScore();
        if (dealerHand.getScore()<=16)
        {
            dealerHand.hit(draw,"Dealer");
        }
    }

}
