package ExecutableClasses;

import ObjectClasses.Deck;
import ObjectClasses.Hand;
import Participants.Dealer;
import Participants.Player;

public class Program
{
/*
Class contains:
Properties/fields: deck(list)
Method(s): setDeck, shuffleDeck, swapCards
 */
    public static void main(String[] args)
    {
        //Declaration and instantiation of the Deck OBJECT.(draw)
        Deck draw = new Deck();

        //setDeck initializes by setting the values in the list.
        draw.setDeck();
        draw.shuffleDeck();

        // Declaration/Instantiation of Player (object).
        Hand playerHand  = new Hand();
        Player player1 = new Player(playerHand);
        player1.setBet();
        player1.dealHand(draw);

        //showPlayer1Hand
        player1.showPlayerHand();

        // Declaration/Instantiation of Dealer (object).
        Hand dealerHand = new Hand();
        Dealer dealer = new Dealer(dealerHand);
        dealer.dealHand(draw);
        dealer.showInitialDealerHand();

        //Show player options
        player1.playerOptions(draw);
        dealer.playDealerHand(draw);

    }

}
