package candycrush;

import java.util.PriorityQueue;

// Player class to store name and score
class Player {

    String name;   // stores player name
    int score;     // stores player score

    // Constructor to initialize player name and score
    Player(String name, int score) {
        this.name = name;
        this.score = score;
    }
}

// Leaderboard class using PriorityQueue to store players by highest score
public class Leaderboard {

    // PriorityQueue with custom comparator to keep highest score first
    PriorityQueue<Player> pq =
            new PriorityQueue<>((a, b) -> b.score - a.score);

    // Method to add player score to leaderboard
    public void addScore(String name, int score) {

        // Create new player object and add it to the priority queue
        pq.add(new Player(name, score));
    }

    // Method to display the player with the highest score
    public void showLeaderboard() {

        // Peek returns the highest priority element (top score)
        Player p = pq.peek();

        // If leaderboard is not empty
        if (p != null) {

            System.out.println("\nLeaderboard");

            // Display player name and score
            System.out.println(p.name + " - " + p.score);
        } 
        else {

            // If no scores are added yet
            System.out.println("No scores yet");
        }
    }
}