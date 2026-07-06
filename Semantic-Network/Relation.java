// Project: Semantic Network
// Author: Alfaisal Bahareth

// This class represents one relation (edge) between two nodes.
public class Relation {

    // The source node of the relation.
    private final ConceptNode from;

    // The target node of the relation.
    private final ConceptNode to;

    // The type of relation (ISA, HAS_PART, etc.).
    private final RelationType type;

    // Create a new relation from one node to another with a given type.
    public Relation(ConceptNode from, ConceptNode to, RelationType type) {
        this.from = from;
        this.to = to;
        this.type = type;
    }

    // Return the source node.
    public ConceptNode getFrom() {
        return from;
    }

    // Return the target node.
    public ConceptNode getTo() {
        return to;
    }

    // Return the type of this relation.
    public RelationType getType() {
        return type;
    }

    // Simple string form for printing the relation.
    @Override
    public String toString() {
        return "Relation{" +
               "from=" + from.getId() +
               ", to=" + to.getId() +
               ", type=" + type +
               '}';
    }
}
