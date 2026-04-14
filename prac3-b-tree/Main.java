
public class Main {

    public static void main(String[] args) {

        Database db = new Database<>(5);
        System.out.println("making db ");
        for (int i = 20; i >= 1; i--) {
            System.out.println("adding thing " + i);
            db.addContainerRecord(i);
            System.out.println(db.printTree());
        }

        System.out.println("containder ids: " + db.countContainerIDs());
        System.out.println("records: " + db.countRecords());
    }

}
