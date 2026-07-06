// Project: Game Tree BST
// Author: Alfaisal Bahareth

package GameTreeProgram;

import java.util.*;
import java.io.*;

public class MainProgram {

    public static void main(String[] args) {

        // Declaration of input and output streams
        Scanner commandIn = null;
        Scanner initialInfoIn = null;
        PrintWriter out = null;

        // Try Block: Attempting to initialize resources and process files.
        // If any file is not found, a FileNotFoundException is thrown and caught in the catch block.
        try {
            File commands = new File("CommandsProgram#3.txt");
            File initialInformation = new File("IntialInformationProgram#3.txt");

            // Check if the necessary input files exist
            if (!(commands.exists() && initialInformation.exists())) {
                System.out.println("Error: Input files are missing.");
                System.exit(0);
            }

            // Initialize input and output streams
            commandIn = new Scanner(commands);
            initialInfoIn = new Scanner(initialInformation);
            out = new PrintWriter(new File("output.txt"));

            // Initialize the game tree
            GameTree gameTree = new GameTree();

            // Read the first line to get the number of players (even if we don't use it directly)
            if (initialInfoIn.hasNextLine()) {
                String firstLine = initialInfoIn.nextLine().trim();
                if (!firstLine.isEmpty()) {
                    int numberOfPlayers = Integer.parseInt(firstLine);
                } else {
                    System.out.println("Error: The first line of the initial information file is empty.");
                    System.exit(0);
                }
            }

            while (commandIn.hasNextLine()) {
                String line = commandIn.nextLine().trim();
                if (line.isEmpty()) continue; // Skip empty lines
                String[] parts = line.split("\\s+");
                String command = parts[0];

                switch (command) {
                    case "STARTUP":
                        out.println("        Welcome to Game Tree Program");
                        out.println("       ---------------------------------------------------------");

                        while (initialInfoIn.hasNextLine()) {
                            String dataLine = initialInfoIn.nextLine().trim();
                            if (dataLine.isEmpty()) continue; // Skip empty lines
                            String[] data = dataLine.split("\\s+");
                            if (data.length < 2) {
                                System.out.println("Error: Invalid data line.");
                                continue;
                            }
                            int playerID = Integer.parseInt(data[0]);
                            String playerName = data[1];
                            gameTree.add_player(playerID, playerName);
                        }
                        
                        break;

                    case "ADD_PLAYER":
                        int id = Integer.parseInt(parts[1]);
                        String name = parts[2];
                        gameTree.add_player(id, name);
                        break;

                    case "DISPLAY_PLAYER_INFO":
                        int playerId = Integer.parseInt(parts[1]);
                        gameTree.display_player_by_ID(playerId, out);
                        break;

                    case "DISPLAY_ALL_PLAYERS":
                        gameTree.display_all_players_info(out);
                        break;

                    case "NUM_OF_PLAYERS":
                        gameTree.num_of_players(out);
                        break;

                    case "UPDATE_PLAYER_INFO":
                        int updateId = Integer.parseInt(parts[1]);
                        gameTree.update_player(updateId, out);
                        break;

                    case "DELETE_PLAYER":
                        int deleteId = Integer.parseInt(parts[1]);
                        gameTree.delete_player(deleteId, out);
                        break;

                    case "QUIT":
                        out.println("\n\n");
                        out.println("			-------------------------------------");
                        out.println("	   	       |	     Good Bye                 |");
                        out.println("                        -------------------------------------\n\n\n");
                        
                        out.close(); // Ensure all data is written to file before exiting
                        System.exit(0);
                        break;
                }
            }

        } catch (FileNotFoundException ex) {
            System.err.println("Error: One of the required files is missing - " + ex.getMessage());
        } catch (NumberFormatException ex) {
            System.err.println("Error: Invalid number format - " + ex.getMessage());
        } finally {
            // Ensure that all resources are closed, even if an exception occurs
            if (commandIn != null) {
                try {
                    commandIn.close();
                } catch (Exception e) {
                    System.err.println("Failed to close commandIn: " + e.getMessage());
                }
            }

            if (initialInfoIn != null) {
                try {
                    initialInfoIn.close();
                } catch (Exception e) {
                    System.err.println("Failed to close initialInfoIn: " + e.getMessage());
                }
            }

            if (out != null) {
                try {
                    out.flush(); // Ensure all data is flushed to the file
                    out.close();
                } catch (Exception e) {
                    System.err.println("Failed to close out: " + e.getMessage());
                }
            }
        }
    }
}
