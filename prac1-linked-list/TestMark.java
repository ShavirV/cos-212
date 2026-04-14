
public class TestMark {

    public int number;
    public String studentNumber;
    public double mark;

    public TestMark next;

    public TestMark(int number, String studentNumber, double mark) {
        this.number = number;
        this.studentNumber = studentNumber;
        this.mark = mark;
    }

    @Override
    public String toString() {
        return recString(this);
    }

    //helper function for recursively traversing the LL
    private String recString(TestMark current) {
        if (current == null) {
            return "";
        }
        String out = "Test" + current.number + ":" + current.studentNumber + "(" + String.format("%.2f", current.mark) + ")";
        if (current.next != null) {
            out += "->" + recString(current.next);
        }
        return out;
    }

}
