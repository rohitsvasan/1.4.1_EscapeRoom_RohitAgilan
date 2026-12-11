/*
* Problem 1: Escape Room
* 
* V1.0
* 10/10/2019
* Copyright(c) 2019 PLTW to present. All rights reserved
*/
import java.util.Scanner;

/**
 * Create an escape room game where the player must navigate
 * to the other side of the screen in the fewest steps, while
 * avoiding obstacles and collecting prizes.
 */
public class EscapeRoom
{
  /* TO-DO: Process game commands from user input:
      right, left, up, down: move player size of move, m, if player try to go off grid or bump into wall, score decreases
      jump over 1 space: player cannot jump over walls
      pick up prize: score increases, if there is no prize, penalty
      help: display all possible commands
      end: reach the far right wall, score increase, game ends, if game ends without reaching far right wall, penalty
      replay: shows number of player steps and resets the board, player or another player can play the same board
        
      if player land on a trap, spring a trap to increase score: the program must first check if there is a trap, if none exists, penalty
      Note that you must adjust the score with any method that returns a score
      Optional: create a custom image for player - use the file player.png on disk
    */

  public static void main(String[] args) 
  {      
    // welcome message
    System.out.println("Welcome to EscapeRoom!");
    System.out.println("Get to the other side of the room, avoiding walls and invisible traps,");
    System.out.println("pick up all the prizes.\n");
    
    GameGUI game = new GameGUI();
    game.createBoard();

    // size of move
    int m = 60; 
    // individual player moves
    int px = 0;
    int py = 0; 
    
    int score = 0;

    Scanner in = new Scanner(System.in);
    String[] validCommands = { "right", "left", "up", "down", "r", "l", "u", "d",
    "jump", "jr", "jumpleft", "jl", "jumpup", "ju", "jumpdown", "jd",
    "pickup", "p", "quit", "q", "replay", "help", "?"};
  
    // set up game
    boolean play = true;
    while (play)
    { 
		System.out.print("Enter command: ");
		String input = in.nextLine().trim().toLowerCase();
        // Requirement 3: Move player 1 space 
            if (input.equals("right") || input.equals("r")) {
                score += game.movePlayer(STEP, 0);
                System.out.println("Moved RIGHT. Steps: " + game.getSteps() + " | Current Score: " + score);
            } 
            else if (input.equals("left") || input.equals("l")) {
                score += game.movePlayer(-STEP, 0);
                System.out.println("Moved LEFT. Steps: " + game.getSteps() + " | Current Score: " + score);
            } 
            else if (input.equals("up") || input.equals("u")) {
                score += game.movePlayer(0, -STEP);
                System.out.println("Moved UP. Steps: " + game.getSteps() + " | Current Score: " + score);
            } 
            else if (input.equals("down") || input.equals("d")) {
                score += game.movePlayer(0, STEP);
                System.out.println("Moved DOWN. Steps: " + game.getSteps() + " | Current Score: " + score);
            } 
            // Requirement 5: Jump over a space (120 pixels)
            else if (input.equals("jump") || input.equals("j")) {
                score += game.movePlayer(STEP * 2, 0);
                System.out.println("JUMPED 2 spaces RIGHT. Current Score: " + score);
            } 
            // Requirement 4: Check and spring a trap at current position
            else if (input.equals("trap") || input.equals("spring")) {
                if (game.isTrap(0, 0)) {
                    score += game.springTrap(0, 0);
                    System.out.println("TRAP SPRUNG! Score updated: " + score);
                } else {
                    System.out.println("No active trap at your current location.");
                }
            } 
            // Requirement 6: Pick up a prize at current position
            else if (input.equals("pickup") || input.equals("p")) {
                score += game.pickupPrize();
                System.out.println("Current Score: " + score);
            } 
            // Requirement 7: Replay the game
            else if (input.equals("replay")) {
                score += game.replay();
                System.out.println("Game REPLAYED. Score updated: " + score);
            } 
            // Requirement 9: Show help message (Does NOT update score)
            else if (input.equals("help") || input.equals("?")) {
                System.out.println("\n--- VALID COMMANDS ---");
                System.out.println("Movement : 'right' (r), 'left' (l), 'up' (u), 'down' (d)");
                System.out.println("Jump     : 'jump' (j)");
                System.out.println("Actions  : 'pickup' (p), 'trap', 'replay'");
                System.out.println("System   : 'help' (?), 'quit' (q)\n");
            }
            // Requirement 10: Quit command (quits the game)
            else if (input.equals("quit") || input.equals("q")) {
                playing = false;
            } 
            else {
                System.out.println("Invalid command. Type 'help' or '?' for a list of commands.");
            }
        }
      // get user command and validate
      System.out.print("Enter command:");
      String input = UserInput.getValidInput(validCommands);

	    /* process user commands*/
    
      /* uncomment when user quits */
	  else if (input.equals("quit") || input.equals("q")) {
      play = false;
	  score += game.endGame();
      System.out.println("Game Over! Total Steps: " + game.getSteps() + " | Final Score: " + score);
    }

    score += game.endGame();

    System.out.println("score=" + score);
    System.out.println("steps=" + game.getSteps());
  }
}

        
