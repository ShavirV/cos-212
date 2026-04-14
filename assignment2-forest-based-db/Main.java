
public class Main {

    public static void main(String[] args) {
        //Output for this is in output.txt
        Database d = new Database("Name", "Surname", "Gender", "Age");
        d.createIndex(3, "Name");
        d.createIndex(3, "Surname");
        d.createIndex(3, "Age");

        d.insert("Liam", "Smith", "Male", "28");
        d.insert("Olivia", "Johnson", "Female", "25");
        d.insert("Ava", "Garcia", "Female", "29");
        d.insert("Elijah", "Miller", "Male", "40");
        d.insert("Henry", "Anderson", "Male", "29");
        System.out.println(d);
        System.out.println("****************Doing the select functions, these are incorrect most likely***************");
        System.out.println(d.selectAll("Age==29"));
        System.out.println(d.selectAll("Age==29", "Gender==Male"));
        d.removeAll("Age==29");
        System.out.println(d);
        SplayTree sTree = new SplayTree();

        System.out.println("Inserting: m, g, t, d, j, p, w");
        sTree.insert(new Data("m", 1)); // root = m
        sTree.insert(new Data("g", 1)); // root = g (splayed)
        sTree.insert(new Data("t", 1)); // root = t
        sTree.insert(new Data("d", 1)); // root = d
        sTree.insert(new Data("j", 1)); // root = j
        sTree.insert(new Data("p", 1)); // root = p
        sTree.insert(new Data("w", 1)); // root = w

        System.out.println("Tree structure after balanced insertions:");
        System.out.println("Root should be 'w'");
        //System.out.println(sTree.toString());

        // Now test splaying on access
        System.out.println("Accessing 'g' (should move 'g' to root):");
        sTree.insert(new Data("g", 1)); // triggers splay
        //System.out.println(sTree.toString());

        // Access middle value to rebalance
        System.out.println("Accessing 'm' (should move 'm' to root):");
        sTree.insert(new Data("m", 1)); // triggers splay
        //System.out.println(sTree.toString());

        System.out.println("Removing 'm'");
        sTree.remove(new Data("m", 1)); // triggers splay
        //System.out.println(sTree.toString());

        System.out.println("Removing 'g'");
        sTree.remove(new Data("g", 1));
        //System.out.println(sTree.toString());

        System.out.println("Accessing 'p'");
        sTree.access(new Data("p", 1));
        //System.out.println(sTree.toString());

        System.out.println("Accessing non existent 'g'");
        sTree.access(new Data("g", 1));
        //System.out.println(sTree.toString());

        // // Edge Case: Query with non-existent values
        // System.out.println("\nEdge Case 3: Query with non-existent value");
        // System.out.println(d.selectAll("Age==35")); // Non-existent age value

        // // Edge Case: Removing data that doesn't exist
        // System.out.println("\nEdge Case 4: Removing non-existent data");
        // d.removeAll("Age==35");
        // System.out.println(d);

        // // Edge Case: Removing all rows with matching criteria
        // System.out.println("\nEdge Case 6: Remove all matching data");
        // d.removeAll("Age==29");
        // System.out.println(d);

        // // Edge Case: Empty table (removing from an empty table)
        // System.out.println("\nEdge Case 7: Removing from empty table");
        // Database emptyDatabase = new Database("Name", "Surname", "Gender", "Age");
        // emptyDatabase.removeAll("Age==30");
        // System.out.println(emptyDatabase);

        System.out.println(d.selectAll("Age==25", "Surname==Johnson"));



    }
}
