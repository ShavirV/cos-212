public class Main {
    private static int memorySize;

    public static int getMemorySize() {
        return memorySize;
    }

    public static void main(String[] args) {
        // Output is in output.txt
        memorySize = 3;
        System.out.println("Simple");
        System.out.println(SimpleExternalMergeSort
                .sort(new File(83, 17, 56, 92, 34, 7, 48, 61, 29, 75, 12, 68, 3, 97, 41, 26, 89, 53, 64, 38)));
        memorySize = 6;
        System.out.println("Polyphase");
        System.out.println(PolyphaseMergeSort
                .sort(new File(83, 17, 56, 92, 34, 7, 48, 61, 29, 75, 12, 68, 3, 97, 41, 26, 89, 53, 64, 38)));
    }

}
