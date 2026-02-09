import java.util.Scanner;

Scanner sc = new Scanner(System.in);

void main() {
    boolean playAgain = true;
    Player player = new Player("Player");

    while (playAgain){
        Deck deck = new Deck();
        deck.shuffleCards();

        player.emptyHand();
        Player dealer = new Player("Dealer");

        System.out.println("Your balance is " + player.balance + " kr");
        int bet = 0;
        while(true){
            System.out.println("Enter bet: ");
            String in = sc.nextLine();
            try {
                bet = Integer.parseInt(in.trim());
                if (!player.canBet(bet)) {
                    System.out.println("Invalid bet. You have: " + player.getBalance());
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid integer.");
            }
        }

        player.bet(bet);

        player.takeCard(deck.drawCard());
        dealer.takeCard(deck.drawCard());
        player.takeCard(deck.drawCard());
        dealer.takeCard(deck.drawCard());

        player.showHand();
        dealer.showOneCard();

        if (player.calculateScore() == 21){
            System.out.println("Blackjack! " + player.getName() + " wins!");
            player.win((bet * 5)/2);
        } else if (dealer.calculateScore() == 21) {
            System.out.println("Blackjack! " + dealer.getName() + " wins!");
            System.out.println("You lost " + bet + " kr. New balance: " + player.getBalance() + " kr");
        }else {
            while (player.calculateScore() < 21) {
                System.out.println("\nDo you want another card? (y/n)");
                String answer = sc.nextLine();
                if (answer.equalsIgnoreCase("y")) {
                    player.takeCard(deck.drawCard());
                    player.showHand();
                } else {
                    break;
                }
            }

            if (player.calculateScore() > 21) {
                System.out.println("\n" + player.getName() + " busted over 21! Dealer wins!");
                System.out.println("You lost " + bet + " kr. New balance: " + player.getBalance() + " kr");
            } else {
                System.out.println("\n--- Dealer's turn ---");
                while (dealer.calculateScore() < 17) {
                    dealer.takeCard(deck.drawCard());
                }
                dealer.showHand();

                if (dealer.calculateScore() > 21) {
                    System.out.println("\n" + dealer.getName() + " busted over 21! " + player.getName() + " wins!");
                    player.win(bet * 2);
                } else {
                    System.out.println("\n--- RESULT ---");
                    int playerScore = player.calculateScore();
                    int dealerScore = dealer.calculateScore();

                    if (playerScore > dealerScore) {
                        System.out.println(player.getName() + " wins! (" + playerScore + " vs " + dealerScore + ")");
                        player.win(bet * 2);
                    } else if (dealerScore > playerScore) {
                        System.out.println(dealer.getName() + " wins! (" + dealerScore + " vs " + playerScore + ")");
                        System.out.println("You lost " + bet + " kr. New balance: " + player.getBalance() + " kr");
                    } else {
                        System.out.println("It's a TIE! (" + playerScore + " points each)");
                        player.win(bet);
                    }
                }
            }
        }

        System.out.println("\nPlay again? (y/n)");
        String again = sc.nextLine();
        playAgain = again.equalsIgnoreCase("y");
    }
}