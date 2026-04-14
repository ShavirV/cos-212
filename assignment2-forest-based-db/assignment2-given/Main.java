public class Main {
    public static void main(String[] args) {
        // Output for this is in output.txt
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
        System.out.println(d.selectAll("Age==29"));
        System.out.println(d.selectAll("Age==29", "Gender==Male"));
        d.removeAll("Age==29");
        System.out.println(d);
    }
}
