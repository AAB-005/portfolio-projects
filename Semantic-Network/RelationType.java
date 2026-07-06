// Project: Semantic Network
// Author: Alfaisal Bahareth

// This enum represents the types of relations in the semantic net.
public enum RelationType {
    // "is-a" relation (e.g., Bird ISA Animal)
    ISA,
    // "has-part" relation (e.g., Bird HAS_PART Wing)
    HAS_PART,
    // "lives-in" relation (e.g., Penguin LIVES_IN Antarctica)
    LIVES_IN,
    // "eats" relation (e.g., Lion EATS Meat)
    EATS
}