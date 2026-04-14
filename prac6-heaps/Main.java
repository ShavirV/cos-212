

public class Main {
    // Output in output.txt
    public static void main(String[] args) {
        DHeap<Integer> dheap = new DHeap<>(3);
        LeftistHeap<Integer> leftistHeap = new LeftistHeap<>();
        SkewHeap<Integer> skewHeap = new SkewHeap<>();

        for (int i = 1; i < 10; i++) {
            dheap.enqueue(i * i);
            dheap.enqueue(-1 * i * i);
            leftistHeap.enqueue(i * i);
            leftistHeap.enqueue(-1 * i * i);
            skewHeap.enqueue(i * i);
            skewHeap.enqueue(-1 * i * i);
            System.out.println(dheap);
            System.out.println(leftistHeap);
            System.out.println(skewHeap);
        }

        for (int i = 0; i < 6; i++){
            dheap.dequeue();
            leftistHeap.dequeue();
            skewHeap.dequeue();
            System.out.println(dheap);
            System.out.println(leftistHeap);
            System.out.println(skewHeap);
        }
    }
}
