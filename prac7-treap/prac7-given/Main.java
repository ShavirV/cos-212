public class Main {

    public static void main(String[] args) {
        LRUTreap LRUTreap = new LRUTreap(5);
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

    }

}