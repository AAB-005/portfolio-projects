// Project: Semantic Network
// Author: Alfaisal Bahareth

import java.util.HashMap;
import java.util.Map;

// This class represents one node (concept) in the semantic network.
public class ConceptNode {

    // Unique id of the node (e.g., "Penguin")
    private final String id;

    // Human-readable label (e.g., "Penguin")
    private final String label;

    // Properties of this node (e.g., canFly = false)
    private final Map<String, String> properties = new HashMap<>();

    // Create a new concept node with an id and a label.
    public ConceptNode(String id, String label) {
        this.id = id;
        this.label = label;
    }

    // Return the id of this node.
    public String getId() {
        return id;
    }

    // Return the label of this node.
    public String getLabel() {
        return label;
    }

    // Return all properties of this node.
    public Map<String, String> getProperties() {
        return properties;
    }

    // Add or update one property of this node.
    public void addProperty(String key, String value) {
        properties.put(key, value);
    }

    // Simple string form for printing the node.
    @Override
    public String toString() {
        return "ConceptNode{" +
               "id='" + id + '\'' +
               ", label='" + label + '\'' +
               ", properties=" + properties +
               '}';
    }
}