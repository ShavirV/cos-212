
public class Main {

    public static void main(String[] args) {

        Gradebook g = new Gradebook();
        g.updateMark(1, "u1", 90);
        g.updateMark(1, "u8", 20);
        g.updateMark(2, "u8", 30);
        g.updateMark(2, "u1", 40);
        g.updateMark(2, "jef", 3);
        g.updateMark(2, "jef", 89);
        g.updateMark(4, "u1", 67);
        g.updateMark(3, "jef", 12);

        System.out.println(g.toString());
        //[4]Test1:u12345678(90.00)->Test1:u87654321(20.00)->Test2:u12345678(40.00)->Test2:u87654321(30.00)
        System.out.println("should be 89: " + g.getMark(2, "jef")[0] + " second mark should be 3: " + g.getMark(2, "jef")[1]);
        // TestMark t1 = new TestMark(10, "987", 33.3);
        // TestMark t2 = new TestMark(1, "123", 77.7);
        // System.out.println(t1.toString());
        // System.out.println(t2.toString());
        // t1.next = t2;
        // System.out.println("\nlinking t1 to t2\n" + t1.toString());
        System.out.println("should be 2 in both indices: " + g.studentParticipation("jef")[0] + " , " + g.studentParticipation("jef")[1]);
        System.out.println("average of u8's marks, shoukd be 25: " + g.studentAverage("u8"));
        g.removeMark(2, "jef");
        System.out.println("removed both test 2's of jef should be empty:\n \nnow checking for 3: " + g.getMark(3, "jef")[0]);
        g.removeMark(99, "dne");
    }
}
