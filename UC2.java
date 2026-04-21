import java.util.Random;

class Player {
    String name;
    char symbol;

    Player(String name) {
        this.name = name;
    }
}

public class UC2 {

    public static void main(String[] args) {

        // Initialize players
        Player player1 = new Player("Player 1");
        Player player2 = new Player("Player 2");

        // Game state variable
        Player currentPlayer;

        // Random number generation (0 or 1)
        Random random = new Random();
        int toss = random.nextInt(2);

        System.out.println(" Toss happening...");
        System.out.println(" Assigning X whoever wins");
        // Conditional logic to decide starter and assign symbols
        if (toss == 0) {
            player1.symbol = 'X';
            player2.symbol = 'O';
            currentPlayer = player1;
            System.out.println("Player 1 WoN! ");
        } else {
            player1.symbol = 'O';
            player2.symbol = 'X';
            currentPlayer = player2;
            System.out.println("Player 2 WoN! ");
        }

        // Output results
        System.out.println(" Symbols Assigned:");
        System.out.println(player1.name + " -> " + player1.symbol);
        System.out.println(player2.name + " -> " + player2.symbol);

        System.out.println("\n " + currentPlayer.name + " starts first!");

        // Store current player info (game state)
        System.out.println("\n Current Player: " + currentPlayer.name + " (" + currentPlayer.symbol + ")");
    }
}