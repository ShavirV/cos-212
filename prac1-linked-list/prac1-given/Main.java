public class Main {
    public static void main(String[] args) {
        Gradebook g = new Gradebook();
        g.updateMark(1, "u12345678", 90);
        g.updateMark(1, "u87654321", 20);
        g.updateMark(2, "u87654321", 30);
        g.updateMark(2, "u12345678", 40);
        System.out.println(g);
    }
}