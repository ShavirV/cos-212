public class Main {

    public static void main(String[] args) {
        LRUTreap LRUTreap = new LRUTreap(5);
        //remove from empty
        LRUTreap.evictFromLRU(1);

        LRUTreap.addToLRU(10);

        LRUTreap.addToLRU(20);
        LRUTreap.accessLRUNode(20);
        LRUTreap.addToLRU(30);
        LRUTreap.addToLRU(40);
        LRUTreap.accessLRUNode(40);
        LRUTreap.addToLRU(50);
        System.out.println("BST Heap:");
        System.out.println(LRUTreap.printTree());
        LRUTreap.addToLRU(60);
        System.out.println("BST Heap:");
        System.out.println(LRUTreap.printTree());
        LRUTreap.addToLRU(60); //duplicate
        System.out.println("BST Heap:");
        System.out.println(LRUTreap.printTree());
        LRUTreap.evictFromLRU(40); //delete existing
        System.out.println("BST Heap:");
        System.out.println(LRUTreap.printTree());
        LRUTreap.evictFromLRU(40); //delete non existent
        System.out.println("BST Heap:");
        System.out.println(LRUTreap.printTree());
        LRUTreap.accessLRUNode(60);
        LRUTreap.accessLRUNode(60);
        LRUTreap.accessLRUNode(50);
        LRUTreap.accessLRUNode(20);
        LRUTreap.accessLRUNode(30);
        LRUTreap.getCapacity();
        LRUTreap.getSize();
        LRUTreap.findLeastPriorityOldestLRUNode();
        LRUTreap.addToLRU(49);
        LRUTreap.accessLRUNode(49);
        LRUTreap.addToLRU(420);
        LRUTreap.accessLRUNode(420);
        LRUTreap.addToLRU(69);
        LRUTreap.accessLRUNode(69);
        System.out.println("BST Heap:");
        System.out.println(LRUTreap.printTree());
    }

}