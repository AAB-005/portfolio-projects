// Project: Semantic Network
// Author: Alfaisal Bahareth

// This class builds a small zoo semantic network and shows some examples.
public class Demo {

    public static void main(String[] args) {
        // Create an empty semantic network.
        SemanticNetwork net = new SemanticNetwork();

        // ===== 1. Create nodes =====
        net.addNode("Entity", "Entity");
        net.addNode("Animal", "Animal");
        net.addNode("Mammal", "Mammal");
        net.addNode("Bird", "Bird");
        net.addNode("Fish", "Fish");
        net.addNode("Carnivore", "Carnivore");
        net.addNode("Herbivore", "Herbivore");
        net.addNode("Penguin", "Penguin");
        net.addNode("Eagle", "Eagle");
        net.addNode("Lion", "Lion");
        net.addNode("Giraffe", "Giraffe");
        net.addNode("Antarctica", "Antarctica");
        net.addNode("Savannah", "Savannah");
        net.addNode("Meat", "Meat");
        net.addNode("Leaves", "Leaves");

        // ===== 2. Add ISA relations (hierarchy) =====
        net.addRelation("Entity", "Animal", RelationType.ISA);
        net.addRelation("Animal", "Mammal", RelationType.ISA);
        net.addRelation("Animal", "Bird", RelationType.ISA);
        net.addRelation("Animal", "Fish", RelationType.ISA);
        net.addRelation("Mammal", "Carnivore", RelationType.ISA);
        net.addRelation("Mammal", "Herbivore", RelationType.ISA);
        net.addRelation("Bird", "Penguin", RelationType.ISA);
        net.addRelation("Bird", "Eagle", RelationType.ISA);
        net.addRelation("Carnivore", "Lion", RelationType.ISA);
        net.addRelation("Herbivore", "Giraffe", RelationType.ISA);

        // ===== 3. Add properties directly on nodes =====

        // Animal: basic shared properties for all animals.
        ConceptNode animal = net.getNode("Animal");
        animal.addProperty("breathes", "true");
        animal.addProperty("isAlive", "true");

        // Bird: properties for all birds.
        ConceptNode bird = net.getNode("Bird");
        bird.addProperty("hasWings", "true");
        bird.addProperty("laysEggs", "true");
        bird.addProperty("canFly", "true");

        // Mammal: properties for all mammals.
        ConceptNode mammal = net.getNode("Mammal");
        mammal.addProperty("hasHair", "true");

        // Carnivore: diet for carnivores.
        ConceptNode carnivore = net.getNode("Carnivore");
        carnivore.addProperty("diet", "meat");

        // Herbivore: diet for herbivores.
        ConceptNode herbivore = net.getNode("Herbivore");
        herbivore.addProperty("diet", "plants");

        // Penguin: override and extra properties.
        ConceptNode penguin = net.getNode("Penguin");
        penguin.addProperty("canFly", "false");   // overrides Bird
        penguin.addProperty("canSwim", "true");

        // Eagle: extra property.
        ConceptNode eagle = net.getNode("Eagle");
        eagle.addProperty("vision", "sharp");

        // ===== 4. Add non-ISA relations (lives-in, eats) =====

        // Where animals live.
        net.addRelation("Penguin", "Antarctica", RelationType.LIVES_IN);
        net.addRelation("Lion", "Savannah", RelationType.LIVES_IN);
        net.addRelation("Giraffe", "Savannah", RelationType.LIVES_IN);

        // What animals eat.
        net.addRelation("Lion", "Meat", RelationType.EATS);
        net.addRelation("Giraffe", "Leaves", RelationType.EATS);

        // ===== 5. Show basic operations =====

        // Print all node ids.
        System.out.println("=== All nodes ===");
        for (ConceptNode node : net.getAllNodes()) {
            System.out.println(node.getId());
        }

        // Print all ISA relations.
        System.out.println("\n=== All ISA relations ===");
        for (Relation r : net.getRelationsOfType(RelationType.ISA)) {
            System.out.println(r);
        }

        // Example: add a new node "Shark" and connect it to Fish.
        System.out.println("\nAdding node 'Shark' and linking it to Fish...");
        net.addNode("Shark", "Shark");
        net.addRelation("Fish", "Shark", RelationType.ISA);

        // Example: remove the relation Lion EATS Meat.
        System.out.println("Removing relation Lion EATS Meat...");
        net.removeRelation("Lion", "Meat", RelationType.EATS);

        // ===== 6. Show inheritance (inference) =====

        // Show all properties of Penguin, including inherited ones.
        System.out.println("\n=== Properties of Penguin (with inheritance) ===");
        for (var entry : net.getAllPropertiesWithInheritance("Penguin").entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }

        // ===== 7. Example query using properties =====

        // Find all nodes where canFly = true.
        System.out.println("\n=== Animals that can fly (canFly = true) ===");
        for (ConceptNode node : net.findByProperty("canFly", "true")) {
            System.out.println(node.getId());
        }

        // Find all animals that live in the Savannah.
        System.out.println("\n=== Animals that live in the Savannah ===");
        for (Relation r : net.getIncomingRelations("Savannah", RelationType.LIVES_IN)) {
            System.out.println(r.getFrom().getId());
        }
    }
}

