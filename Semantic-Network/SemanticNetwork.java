// Project: Semantic Network
// Author: Alfaisal Bahareth

import java.util.*;

// This class represents the whole semantic network (graph).
public class SemanticNetwork {

    // All nodes in the network, stored by id.
    private final Map<String, ConceptNode> nodes = new HashMap<>();

    // All relations (edges) in the network.
    private final List<Relation> relations = new ArrayList<>();

    // ===== Basic node operations =====

    // Add a new node with the given id and label.
    public ConceptNode addNode(String id, String label) {
        if (nodes.containsKey(id)) {
            throw new IllegalArgumentException("Node with id '" + id + "' already exists.");
        }
        ConceptNode node = new ConceptNode(id, label);
        nodes.put(id, node);
        return node;
    }

    // Remove a node by id, and also remove its relations.
    public void removeNode(String id) {
        ConceptNode node = nodes.remove(id);
        if (node == null) return;

        // Remove all relations that start from or go to this node.
        relations.removeIf(r -> r.getFrom().equals(node) || r.getTo().equals(node));
    }

    // Get a node by id (or null if not found).
    public ConceptNode getNode(String id) {
        return nodes.get(id);
    }

    // Get all nodes in the network.
    public Collection<ConceptNode> getAllNodes() {
        return nodes.values();
    }

    // ===== Basic relation operations =====

    // Add a relation between two existing nodes.
    public void addRelation(String fromId, String toId, RelationType type) {
        ConceptNode from = getNode(fromId);
        ConceptNode to = getNode(toId);

        // Both nodes must exist before we can connect them.
        if (from == null || to == null) {
            throw new IllegalArgumentException("Both nodes must exist to add a relation.");
        }

        Relation relation = new Relation(from, to, type);
        relations.add(relation);
    }

    // Remove a relation that matches from, to, and type.
    public void removeRelation(String fromId, String toId, RelationType type) {
        relations.removeIf(r ->
            r.getFrom().getId().equals(fromId) &&
            r.getTo().getId().equals(toId) &&
            r.getType() == type
        );
    }

    // Get all relations in the network.
    public List<Relation> getRelations() {
        return Collections.unmodifiableList(relations);
    }

    // Get all relations of a specific type (e.g., all ISA links).
    public List<Relation> getRelationsOfType(RelationType type) {
        List<Relation> result = new ArrayList<>();
        for (Relation r : relations) {
            if (r.getType() == type) {
                result.add(r);
            }
        }
        return result;
    }

    // Get all outgoing relations from a node, optionally filtered by type.
    public List<Relation> getOutgoingRelations(String fromId, RelationType type) {
        List<Relation> result = new ArrayList<>();
        for (Relation r : relations) {
            boolean fromMatches = r.getFrom().getId().equals(fromId);
            boolean typeMatches = (type == null || r.getType() == type);
            if (fromMatches && typeMatches) {
                result.add(r);
            }
        }
        return result;
    }

    // Get all incoming relations to a node, optionally filtered by type.
    public List<Relation> getIncomingRelations(String toId, RelationType type) {
        List<Relation> result = new ArrayList<>();
        for (Relation r : relations) {
            boolean toMatches = r.getTo().getId().equals(toId);
            boolean typeMatches = (type == null || r.getType() == type);
            if (toMatches && typeMatches) {
                result.add(r);
            }
        }
        return result;
    }

    // ===== ISA helper methods (used for inheritance) =====

    // Get the direct ISA parents of a node (one step up).
    public List<ConceptNode> getIsaParents(String id) {
        List<ConceptNode> parents = new ArrayList<>();
        // Parents are nodes that have an ISA relation to this node.
        for (Relation r : getIncomingRelations(id, RelationType.ISA)) {
            parents.add(r.getFrom());
        }
        return parents;
    }

    // Get the direct ISA children of a node (one step down).
    public List<ConceptNode> getIsaChildren(String id) {
        List<ConceptNode> children = new ArrayList<>();
        // Children are nodes that this node has ISA relation to.
        for (Relation r : getOutgoingRelations(id, RelationType.ISA)) {
            children.add(r.getTo());
        }
        return children;
    }

    // Get all ancestors of a node via ISA links (used for inheritance).
    public Set<ConceptNode> getIsaAncestors(String id) {
        Set<ConceptNode> result = new LinkedHashSet<>();
        ConceptNode start = getNode(id);
        if (start == null) return result;

        // Use a stack for depth-first search up the ISA links.
        Deque<ConceptNode> stack = new ArrayDeque<>();
        stack.push(start);

        while (!stack.isEmpty()) {
            ConceptNode current = stack.pop();
            // For each parent of the current node...
            for (ConceptNode parent : getIsaParents(current.getId())) {
                // Add parent only if not already seen.
                if (result.add(parent)) {
                    stack.push(parent);
                }
            }
        }

        // Do not include the start node itself as its own ancestor.
        result.remove(start);
        return result;
    }

    // Get all properties of a node, including inherited ones.
    public Map<String, String> getAllPropertiesWithInheritance(String id) {
        ConceptNode node = getNode(id);
        if (node == null) {
            throw new IllegalArgumentException("Node not found: " + id);
        }

        // Use LinkedHashMap to keep a stable order.
        Map<String, String> combined = new LinkedHashMap<>();

        // 1. Add properties from all ancestors (more general concepts).
        for (ConceptNode ancestor : getIsaAncestors(id)) {
            combined.putAll(ancestor.getProperties());
        }

        // 2. Add this node's own properties (override parents if same key).
        combined.putAll(node.getProperties());

        return combined;
    }

    // Find all nodes where a given property has a given value
    // (using inherited properties too).
    public List<ConceptNode> findByProperty(String key, String value) {
        List<ConceptNode> result = new ArrayList<>();
        for (ConceptNode node : nodes.values()) {
            // Get all properties for this node, including inheritance.
            String v = getAllPropertiesWithInheritance(node.getId()).get(key);
            if (v != null && v.equals(value)) {
                result.add(node);
            }
        }
        return result;
    }
}