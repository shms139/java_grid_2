package ui;

import java.util.*;
import logic.*;
import model.*;

public class GameController {

    private static class Result {
        List<Position> path;
        int steps;
        int cost;

        Result(List<Position> path, int cost) {
            this.path = path;
            this.steps = (path == null) ? -1 : path.size() - 1;
            this.cost = cost;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Grid grid = new Grid(10, 10);

        System.out.println("===== INITIAL GRID =====");
        grid.printGrid(grid.getStart());

        Map<String, Result> results = new LinkedHashMap<>();



       while (true) {
    System.out.println("\nChoose Option:");
    System.out.println("1 - Manual Play");
    System.out.println("2 - BFS");
    System.out.println("3 - DFS");
    System.out.println("4 - UCS");
   // System.out.println("5 - Dijkstra");
    System.out.println("5 - Hill Climbing");
    System.out.println("6 - A*");
    System.out.println("7 - Compare Results");
    System.out.println("8 - Exit");
  //  System.out.println("1 - Manual Play");

//System.out.println("9 - Two Players");  

    String choice = sc.nextLine();
    
    switch (choice) {
        case "1":
            playManual(grid, sc);
            break;
        case "2":
            runBFS(grid, results);
            break;
        case "3":
            runDFS(grid, results);
            break;
        case "4":
            runUCS(grid, results);
            break;
        case "5":
            runHillClimping(grid, results);
            break;
        case "6":
            runAStar(grid, results);
            break;
        case "7":
            compare(results);
            break;
        case "8":
            System.out.println("Exit.");
            return;
        
        // case "9":
        //     playTwoPlayers(grid, sc);
        //     break;
            
        default:
            System.out.println("Invalid choice");
    }
    
}
    }

    // ---------- Manual Play ----------
    private static void playManual(Grid grid, Scanner sc) {
        GameState state = new GameState(grid);

        while (true) {
          //  System.out.println("\n===== Manual Play =====");
            state.print();

            if (state.isGoal()) {
             //   System.out.println("Reached the Goal!");
                break;
            }

            System.out.println("Move: W (Up), S (Down), A (Left), D (Right), Q (Quit)");
            String in = sc.nextLine().toUpperCase();

            switch (in) {
                case "W":
                    state.apply(Move.UP);
                    break;
                case "S":
                    state.apply(Move.DOWN);
                    break;
                case "A":
                    state.apply(Move.LEFT);
                    break;
                case "D":
                    state.apply(Move.RIGHT);
                    break;
                case "Q":
                    return;
                default:
                    System.out.println("Invalid move");
            }
        }

        System.out.println("Manual play finished. Total cost: " + state.getCost());
    }

    // ---------- BFS ----------
    private static void runBFS(Grid grid, Map<String, Result> results) {
        GameState state = new GameState(grid);
        List<Position> path = SearchAlgorithms.bfs(state);

        System.out.println("\n===== BFS RESULT =====");
        printGridWithPath(grid, path);
        int cost = computeCost(grid, path);
        results.put("BFS", new Result(path, cost));
    }

    // ---------- DFS ----------
    private static void runDFS(Grid grid, Map<String, Result> results) {
        GameState state = new GameState(grid);
        List<Position> path = SearchAlgorithms.dfs(state);

        System.out.println("\n===== DFS RESULT =====");
        printGridWithPath(grid, path);
        int cost = computeCost(grid, path);
        results.put("DFS", new Result(path, cost));
    }

    // ---------- UCS ----------
    private static void runUCS(Grid grid, Map<String, Result> results) {
        GameState state = new GameState(grid);
        List<Position> path = UCS.ucs(state);

        System.out.println("\n===== UCS RESULT =====");
        printGridWithPath(grid, path);
        int cost = computeCost(grid, path);
        results.put("UCS", new Result(path, cost));
    }




    //------------ hill 
        private static void runHillClimping(Grid grid, Map<String, Result> results) {
    GameState stateH = new GameState(grid);
    List<Position> pathH = HillClimbing.hillClimb(stateH);

    System.out.println("\n===== Hill Climbing RESULT =====");
    printGridWithPath(grid, pathH);

    int costH = computeCost(grid, pathH);
    results.put("HillClimbing", new Result(pathH, costH));
        }

    private static void runAStar(Grid grid, Map<String, Result> results) {
        GameState state = new GameState(grid);
        List<Position> path = AStar.aStar(state);
    
        System.out.println("\n===== A* RESULT =====");
        printGridWithPath(grid, path);
    
        int cost = computeCost(grid, path);
        results.put("A*", new Result(path, cost));
    }
        
    // ----------  print the streat ----------

    private static void printGridWithPath(Grid grid, List<Position> path) {
        if (path == null) {
            System.out.println("No Path Found");
            return;
        }

        for (Position p : path) {
            System.out.print(p + " ");
        }
        System.out.println("\nSteps: " + (path.size() - 1));
    }

    // ---------- calculate the coast ----------
    private static int computeCost(Grid grid, List<Position> path) {
        if (path == null) return 0;
        GameState temp = new GameState(grid);
        for (int i = 1; i < path.size(); i++) {
            Move mv = Move.fromPositions(path.get(i - 1), path.get(i));
            temp.apply(mv);
        }
        return temp.getCost();
    }

    private static void compare(Map<String, Result> results) {


        System.out.println("\n===== COMPARISON =====");
    

        for (String name : results.keySet()) {
        
            Result r = results.get(name);
    
            if (r.steps == -1) {
        
                System.out.println(name + " -> No Path Found");
        
            } else {
        
                System.out.println(name + " -> Steps: " + r.steps + " | Cost: " + r.cost);
        
            }
        }
    
        String bestSteps = null;

        int minSteps = Integer.MAX_VALUE;
    

        String bestCost = null;
        
        int minCost = Integer.MAX_VALUE;
    
        
        for (String name : results.keySet()) {
            Result r = results.get(name);
    
            if (r.steps == -1)
                continue;
    
            if (r.steps < minSteps) {
                minSteps = r.steps;
                bestSteps = name;
            }
    
            if (r.cost < minCost) {
                minCost = r.cost;
                bestCost = name;
            }
        }
    
        System.out.println("\nBest (Steps): " + bestSteps);
        System.out.println("Best (Cost): " + bestCost);
    }





    private static void playTwoPlayers(Grid grid, Scanner sc) {
        int[] steps = new int[2];
    
        for (int player = 0; player < 2; player++) {
          //  System.out.println("\n===== Player " + (player+1) + " Turn =====");
            GameState state = new GameState(grid);
    
            while (!state.isGoal()) {
                state.print();
                System.out.println("Move: W (Up), S (Down), A (Left), D (Right), Q (Quit)");
                String in = sc.nextLine().toUpperCase();
                switch (in) {
                    case "W": state.apply(Move.UP); break;
                    case "S": state.apply(Move.DOWN); break;
                    case "A": state.apply(Move.LEFT); break;
                    case "D": state.apply(Move.RIGHT); break;
                    case "Q": return;
                }
            }
    
            steps[player] = state.getCost(); 
         //   System.out.println("Player " + (player+1) + " finished in " + steps[player] + " steps.");
        }
    
    //     if (steps[0] < steps[1]) {
    //         System.out.println("Player 1 Wins!");
    //     } else if (steps[1] < steps[0]) {
    //         System.out.println("Player 2 Wins!");
    //     } else {
    //         System.out.println("It's a Tie!");
    //     }
     }
    
    

    
}
