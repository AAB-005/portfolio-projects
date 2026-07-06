// Project: Game Tree BST
// Author: Alfaisal Bahareth

package GameTreeProgram;

public class PlayerNode {
    
    // Data fields
    
    private int playerID;
    private String Playername;
    private int stamina = 15; // Default stamina level set here
    
    // The left and right child references of this node in the tree, initialized to null by default in Java
    private PlayerNode right;
    private PlayerNode left;
    
    // Constructor: Initializes the player node with ID and name, while left and right are automatically set to null
    
    public PlayerNode(int playerID, String Playername){
        this.playerID = playerID;
        this.Playername = Playername;
        // Stamina is set to 15 by default; left and right are set to null by default (implicitly by Java)
    }
    
    // Getters and Setters

    public int getPlayerID() {
        return playerID;
    }

    public void setPlayerID(int playerID) {
        this.playerID = playerID;
    }

    public String getPlayername() {
        return Playername;
    }

    public void setPlayername(String Playername) {
        this.Playername = Playername;
    }

    public int getStamina() {
        return stamina;
    }

    public void setStamina(int stamina) {
        this.stamina = stamina;
    }

    public PlayerNode getRight() {
        return right;
    }

    public void setRight(PlayerNode right) {
        this.right = right;
    }

    public PlayerNode getLeft() {
        return left;
    }

    public void setLeft(PlayerNode left) {
        this.left = left;
    }
    
    
    
    
}
