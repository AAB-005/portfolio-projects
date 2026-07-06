// Project: Game Tree BST
// Author: Alfaisal Bahareth

package GameTreeProgram;

import java.io.*;

public class GameTree {
    
    // Data fields
    
    private PlayerNode root;
    
    public GameTree(){
        root = null;
    }
    
    // Note that I omitted the constructor since root is null by default
    
    
    // Operations/Methods
    
    // Tree-Related Methods
    // These methods are directly associated with the manipulation of the tree structure itself.
    
    
    // Public method to add a player to the binary search tree.
    // It initializes the recursive insertion process starting from the root.
    public void add_player(int playerID, String playerName){
        root = insert(root, playerID, playerName);
    }
    

    // Private helper method to insert a new player node into the binary search tree.
    // This method is called recursively until the correct position for the new node is found.
    private PlayerNode insert(PlayerNode pointer, int playerID, String playerName){
        
        // Base case: if the current subtree root is null, create and return a new player node.
        if(pointer == null){
            PlayerNode newNode = new PlayerNode(playerID, playerName);
            return newNode;
        }
        else {
            // If the playerID is less than the current node's ID, go left in the tree.
            if(playerID < pointer.getPlayerID())
                pointer.setLeft(insert(pointer.getLeft(), playerID, playerName));
            // Otherwise, go right in the tree. This handles greater than or equal cases.
            else                
                pointer.setRight(insert(pointer.getRight(), playerID, playerName));
        }
        // Return the current node, including any modifications to its left or right children.
        return pointer;
    }
    
    // Method to delete a player from the tree
    public void delete_player(int playerID, PrintWriter out){
        // Call the recursive delete method to remove the player from the tree
        root = deleteRec(root, playerID, out);
    }
    
    // Recursive helper method to delete a player from the tree
        private PlayerNode deleteRec(PlayerNode pointer, int playerID, PrintWriter out) {
        if (pointer == null) return pointer;

        if (playerID < pointer.getPlayerID()) {
            pointer.setLeft(deleteRec(pointer.getLeft(), playerID, out));
        } else if (playerID > pointer.getPlayerID()) {
            pointer.setRight(deleteRec(pointer.getRight(), playerID, out));
        } else {
            if (pointer.getLeft() == null) return pointer.getRight();
            else if (pointer.getRight() == null) return pointer.getLeft();

            PlayerNode successor = minValueNode(pointer.getRight());
            pointer.setPlayerID(successor.getPlayerID());
            pointer.setPlayername(successor.getPlayername());
            pointer.setRight(deleteRec(pointer.getRight(), successor.getPlayerID(), out));
        }
        return pointer;
    }
    
    private PlayerNode minValueNode(PlayerNode root) {
        PlayerNode current = root;
        while (current.getLeft() != null) {
            current = current.getLeft();
        }
        return current;
    }
        

    // Linked List Analogy Methods
    // These methods deal with player data and operations that can be conceptually
    // linked to operations on a linked list
    
    // Public method to search for a player by their player ID.
    // It initializes the recursive search process starting from the root.
    public PlayerNode search_player(int playerID){
        return search(root, playerID);
    }
    
    // Private helper method to search for a player node in the binary search tree.
    // This method is called recursively until the player is found or the end of a branch is reached.
    private PlayerNode search(PlayerNode pointer, int playerID){
        // Base case: if the current subtree root is null or the player ID matches, return the current node.
        if(pointer == null || pointer.getPlayerID() == playerID){
            return pointer;
        }
        else {
            // Recursive case: Navigate left if the search ID is less than the current node's ID.
            if (playerID < pointer.getPlayerID()) 
                return search(pointer.getLeft(), playerID);
            // Recursive case: Navigate right if the search ID is greater than the current node's ID.
            else 
                return search(pointer.getRight(), playerID);
        }
    }
    
    // Method to update the stamina of a player
    public void update_player(int playerID, PrintWriter out){
        PlayerNode player = search_player(playerID);
        if (player != null) {
            int newStamina = player.getStamina() - 5;
            player.setStamina(newStamina);
            if (newStamina <= 0) {
                out.println("The stamina level for the player <" + player.getPlayername() + "> reaches zero " + "and <" + player.getPlayername() + "> left the game!");
                out.println("===================================================================================================\n");
                delete_player(playerID, out);
            } 
            else {
                out.println("The player <" + player.getPlayername() + "> received a hit and the stamina level reduced by 5");
                out.println("===================================================================================================\n");
            }
        } 
        else {
            out.println("Not found any player with ID number <" + playerID + ">");
            out.println("===================================================================================================\n");
        }
    }
    
    // Method to display all players in in-order traversal
    public void display_all_players_info(PrintWriter out){
        out.println("The players existed in the game are:\n\n");
        out.println("       PlayerID         Player Name      Stamina level");
        out.println("---------------------------------------------------");
        // Perform in-order traversal to print each player's details
        displayAllPlayersRec(root, out);
        // Print the footer
        out.println("\n===================================================================================================\n");
    }
    
    // Helper method for pre-order traversal
    private void displayAllPlayersRec(PlayerNode pointer, PrintWriter out){
        // Base case: if the current node is null, return
        if(pointer != null){
            
            // Print the current node's details
            out.printf("\t%d\t\t%s\t\t%d\t\n", pointer.getPlayerID(), pointer.getPlayername(), pointer.getStamina());
            
            // Recursively print the left subtree 
            displayAllPlayersRec(pointer.getLeft(), out);
            
            // Recursively print the right subtree
            displayAllPlayersRec(pointer.getRight(), out);
        }
    }
    
    // Method to display a single player's information by ID
    public void display_player_by_ID(int playerID, PrintWriter out){
        PlayerNode player = search_player(playerID);
        if (player != null){ 
            out.printf("Player with ID <%d> is <%s> and the stamina level is <%d>\n", player.getPlayerID(), player.getPlayername(), player.getStamina());
            out.println("===================================================================================================\n");
        } else {
            out.println("Not found any player with ID number <" + playerID + ">");
            out.println("===================================================================================================\n");
        }
    }
    
    // Method to count and display the total number of players
    public void num_of_players(PrintWriter out){
        int count = countPlayers(root);
        out.println("Number of players: " + count);
        out.println("===================================================================================================\n");
    }
    
    // Recursive helper method to count the number of players in the tree
    private int countPlayers(PlayerNode pointer){
        if (pointer == null) 
            return 0;
        else 
            return 1 + countPlayers(pointer.getLeft()) + countPlayers(pointer.getRight());
    }
}