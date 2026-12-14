/*
- Problem 1: Escape Room
- 
- V1.0
- 10/10/2019
- Copyright(c) 2019 PLTW to present. All rights reserved
*/
import java.util.Scanner;

/**
- Create an escape room game where the player must navigate
- to the other side of the screen in the fewest steps, while
- avoiding obstacles and collecting prizes.
 */
public class EscapeRoom
{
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
    int score = 0;

    Scanner in = new Scanner(System.in);
  
    // set up game
    boolean play = true;
    while (play)
    { 
      System.out.print("Enter command: ");
      String input = in.nextLine().trim().toLowerCase();
      
      // Move player 1 space 
      if (input.equals("right") || input.equals("r")) {
        score += game.movePlayer(m, 0);
        System.out.println("Moved RIGHT. Steps: " + game.getSteps() + "  Current Score: " + score);
      } 
      else if (input.equals("left") || input.equals("l")) {
        score += game.movePlayer(-m, 0);
        System.out.println("Moved LEFT. Steps: " + game.getSteps() + "  Current Score: " + score);
      } 
      else if (input.equals("up") || input.equals("u")) {
        score += game.movePlayer(0, -m);
        System.out.println("Moved UP. Steps: " + game.getSteps() + "  Current Score: " + score);
      } 
      else if (input.equals("down") || input.equals("d")) {
        score += game.movePlayer(0, m);
        System.out.println("Moved DOWN. Steps: " + game.getSteps() + "  Current Score: " + score);
      } 
      // Jump over a space (120 pixels) in all 4 directions
      else if (input.equals("jump") || input.equals("jr")) {
        score += game.movePlayer(m * 2, 0);
        System.out.println("JUMPED 2 spaces RIGHT. Steps: " + game.getSteps() + "  Current Score: " + score);
      } 
      else if (input.equals("jumpleft") || input.equals("jl")) {
        score += game.movePlayer(-m * 2, 0);
        System.out.println("JUMPED 2 spaces LEFT. Steps: " + game.getSteps() + "  Current Score: " + score);
      } 
      else if (input.equals("jumpup") || input.equals("ju")) {
        score += game.movePlayer(0, -m * 2);
        System.out.println("JUMPED 2 spaces UP. Steps: " + game.getSteps() + "  Current Score: " + score);
      } 
      else if (input.equals("jumpdown") || input.equals("jd")) {
        score += game.movePlayer(0, m * 2);
        System.out.println("JUMPED 2 spaces DOWN. Steps: " + game.getSteps() + "  Current Score: " + score);
      } 
      // Check and spring an adjacent trap
      else if (input.equals("trap") || input.equals("spring")) {
        if (game.isTrap(m, 0)) {
          score += game.springTrap(m, 0);
          System.out.println("TRAP SPRUNG! Current Score: " + score);
        } else if (game.isTrap(-m, 0)) {
          score += game.springTrap(-m, 0);
          System.out.println("TRAP SPRUNG! Current Score: " + score);
        } else if (game.isTrap(0, m)) {
          score += game.springTrap(0, m);
          System.out.println("TRAP SPRUNG! Current Score: " + score);
        } else if (game.isTrap(0, -m)) {
          score += game.springTrap(0, -m);
          System.out.println("TRAP SPRUNG! Current Score: " + score);
        } else {
          score += game.springTrap(0, 0);
          System.out.println("No trap nearby! Penalty applied. Current Score: " + score);
        }
      } 
      // Pick up a prize at current position
      else if (input.equals("pickup") || input.equals("p")) {
        score += game.pickupPrize();
        System.out.println("Current Score: " + score);
      } 
      // Replay the game
      else if (input.equals("replay")) {
        System.out.println("Steps taken before replay: " + game.getSteps());
        score = game.replay();
        System.out.println("Game REPLAYED. Score reset to: " + score);
      } 
      // Show help message
      else if (input.equals("help") || input.equals("?")) {
        System.out.println("\n--- VALID COMMANDS ---");
        System.out.println("Movement : 'right' (r), 'left' (l), 'up' (u), 'down' (d)");
        System.out.println("Jump     : 'jump'/'jr', 'jumpleft' (jl), 'jumpup' (ju), 'jumpdown' (jd)");
        System.out.println("Actions  : 'pickup' (p), 'trap', 'replay'");
        System.out.println("System   : 'help' (?), 'quit' (q)\n");
      }
      // Quit command (quits the game)
      else if (input.equals("quit") || input.equals("q")) {
        play = false;
        score += game.endGame();
        System.out.println("Game Over! Total Steps: " + game.getSteps() + " | Final Score: " + score);
      }
      else {
        System.out.println("Invalid command. Type 'help' or '?' for a list of commands.");
      }
    }

    in.close();
  }
}/*
- Problem 1: Escape Room
- 
- V1.0
- 10/10/2019
- Copyright(c) 2019 PLTW to present. All rights reserved
*/
import java.util.Scanner;

/**
- Create an escape room game where the player must navigate
- to the other side of the screen in the fewest steps, while
- avoiding obstacles and collecting prizes.
 */
public class EscapeRoom
{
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
    int score = 0;

    Scanner in = new Scanner(System.in);
  
    // set up game
    boolean play = true;
    while (play)
    { 
      System.out.print("Enter command: ");
      String input = in.nextLine().trim().toLowerCase();
      
      // Move player 1 space 
      if (input.equals("right") || input.equals("r")) {
        score += game.movePlayer(m, 0);
        System.out.println("Moved RIGHT. Steps: " + game.getSteps() + "  Current Score: " + score);
      } 
      else if (input.equals("left") || input.equals("l")) {
        score += game.movePlayer(-m, 0);
        System.out.println("Moved LEFT. Steps: " + game.getSteps() + "  Current Score: " + score);
      } 
      else if (input.equals("up") || input.equals("u")) {
        score += game.movePlayer(0, -m);
        System.out.println("Moved UP. Steps: " + game.getSteps() + "  Current Score: " + score);
      } 
      else if (input.equals("down") || input.equals("d")) {
        score += game.movePlayer(0, m);
        System.out.println("Moved DOWN. Steps: " + game.getSteps() + "  Current Score: " + score);
      } 
      // Jump over a space (120 pixels) in all 4 directions
      else if (input.equals("jump") || input.equals("jr")) {
        score += game.movePlayer(m * 2, 0);
        System.out.println("JUMPED 2 spaces RIGHT. Steps: " + game.getSteps() + "  Current Score: " + score);
      } 
      else if (input.equals("jumpleft") || input.equals("jl")) {
        score += game.movePlayer(-m * 2, 0);
        System.out.println("JUMPED 2 spaces LEFT. Steps: " + game.getSteps() + "  Current Score: " + score);
      } 
      else if (input.equals("jumpup") || input.equals("ju")) {
        score += game.movePlayer(0, -m * 2);
        System.out.println("JUMPED 2 spaces UP. Steps: " + game.getSteps() + "  Current Score: " + score);
      } 
      else if (input.equals("jumpdown") || input.equals("jd")) {
        score += game.movePlayer(0, m * 2);
        System.out.println("JUMPED 2 spaces DOWN. Steps: " + game.getSteps() + "  Current Score: " + score);
      } 
      // Check and spring an adjacent trap
      else if (input.equals("trap") || input.equals("spring")) {
        if (game.isTrap(m, 0)) {
          score += game.springTrap(m, 0);
          System.out.println("TRAP SPRUNG! Current Score: " + score);
        } else if (game.isTrap(-m, 0)) {
          score += game.springTrap(-m, 0);
          System.out.println("TRAP SPRUNG! Current Score: " + score);
        } else if (game.isTrap(0, m)) {
          score += game.springTrap(0, m);
          System.out.println("TRAP SPRUNG! Current Score: " + score);
        } else if (game.isTrap(0, -m)) {
          score += game.springTrap(0, -m);
          System.out.println("TRAP SPRUNG! Current Score: " + score);
        } else {
          score += game.springTrap(0, 0);
          System.out.println("No trap nearby! Penalty applied. Current Score: " + score);
        }
      } 
      // Pick up a prize at current position
      else if (input.equals("pickup") || input.equals("p")) {
        score += game.pickupPrize();
        System.out.println("Current Score: " + score);
      } 
      // Replay the game
      else if (input.equals("replay")) {
        System.out.println("Steps taken before replay: " + game.getSteps());
        score = game.replay();
        System.out.println("Game REPLAYED. Score reset to: " + score);
      } 
      // Show help message
      else if (input.equals("help") || input.equals("?")) {
        System.out.println("\n--- VALID COMMANDS ---");
        System.out.println("Movement : 'right' (r), 'left' (l), 'up' (u), 'down' (d)");
        System.out.println("Jump     : 'jump'/'jr', 'jumpleft' (jl), 'jumpup' (ju), 'jumpdown' (jd)");
        System.out.println("Actions  : 'pickup' (p), 'trap', 'replay'");
        System.out.println("System   : 'help' (?), 'quit' (q)\n");
      }
      // Quit command (quits the game)
      else if (input.equals("quit") || input.equals("q")) {
        play = false;
        score += game.endGame();
        System.out.println("Game Over! Total Steps: " + game.getSteps() + " | Final Score: " + score);
      }
      else {
        System.out.println("Invalid command. Type 'help' or '?' for a list of commands.");
      }
    }

    in.close();
  }
}
