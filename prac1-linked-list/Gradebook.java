
public class Gradebook {

    public TestMark marks;

    public Gradebook() {
        marks = null;
    }

    @Override
    public String toString() {
        if (marks == null) {
            return "";
        }
        String ret = "[" + numMarks(marks, 0) + "]";
        ret += marks.toString();
        return ret;
    }

    //helper function to get number of marks (can also use later)
    private int numMarks(TestMark current, int num) {
        if (current == null) {
            return num;
        }
        return numMarks(current.next, ++num);
    }

    //adds a new mark to the gradebook
    public void updateMark(int number, String studentNumber, double mark) {
        TestMark insert = new TestMark(number, studentNumber, mark);

        //empty list case
        if (marks == null) {
            marks = insert;
            return;
        }
        //new head case
        if (marks.number > number || (marks.number == number && marks.mark < mark)) {
            insert.next = marks;
            marks = insert;
            return;
        }
        recInsert(marks, marks.next, insert);
    }

    //helper function for recursive traversal
    private void recInsert(TestMark prev, TestMark current, TestMark insert) {
        //find the appropriate place for the new node
        //end of list case, insert at tail
        if (current == null) {
            prev.next = insert;
            return;
        }
        //less than current, insert in between prev and current
        if (insert.number < current.number) {
            prev.next = insert;
            insert.next = current;
            return;
        }
        //sub-cases for equal test number, now compare mark (highest mark towards head)
        if (current.number == insert.number) {
            //higher so goes before current
            if (insert.mark > current.mark) {
                prev.next = insert;
                insert.next = current;
                return;
            } //preserve input order (oldest closer to head)
            else if (insert.mark == current.mark) {
                recInsert(current, current.next, insert);
                return;
            }
        }
        //escaped without triggering end conditions, so go to next node
        recInsert(current, current.next, insert);

    }

    public void removeMark(int number, String studentNumber) {
        if (marks != null) {
            marks = recRemove(null, marks, number, studentNumber);
        }
    }

    private TestMark recRemove(TestMark prev, TestMark current, int number, String studentNumber) {
        //reached end of the list, stop
        if (current == null) {
            return null;
        }
        //cond for deletion
        if (current.number == number && current.studentNumber.equals(studentNumber)) {
            return recRemove(current, current.next, number, studentNumber);
        }
        //go to next node and check
        current.next = recRemove(current, current.next, number, studentNumber);
        return current;
    }

    public Double[] getMark(int number, String studentNumber) {
        if (marks == null) {
            return new Double[0];
        }

        Gradebook filtered = extractMarks(marks, new Gradebook(), number, studentNumber);

        //handle null edge case
        if (filtered.marks == null) {
            return new Double[0];
        }
        int nMarks = numMarks(filtered.marks, 0); //use the helper function from earlier to get the number of marks in the filtered list
        Double[] ret = new Double[nMarks];
        //now extract the values from filtered and add to the array
        return recPopulate(ret, 0, filtered.marks);

    }

    //helper function to get the desired marks and add them to a temp gradebook
    private Gradebook extractMarks(TestMark current, Gradebook ret, int number, String studentNumber) {
        //traverse and look for matches

        //end of the list
        if (current == null) {
            return ret;
        }
        //cond to add to new list
        if (current.number == number && current.studentNumber.equals(studentNumber)) {
            ret.updateMark(current.number, current.studentNumber, current.mark);
        }
        //go to next node and repeat
        return extractMarks(current.next, ret, number, studentNumber);
    }

    //helper function to populate the array with vals from extractMarks and populate from the
    private Double[] recPopulate(Double[] in, int index, TestMark current) {
        //populating the array starting from the end so end when below 0
        if (index >= in.length || current == null) {
            return in;
        }
        in[index] = current.mark;
        //move on to next node and index
        return recPopulate(in, ++index, current.next);
    }

    public Integer[] studentParticipation(String studentNumber) {
        if (marks == null) {
            return new Integer[0];
        }
        //fill array with test numbers that meet the cond
        return recParticipation(studentNumber, marks, new Integer[0], -1); //-1 because null is giving me a headache like NO SHIT ITS A NULL POINTER YOU POES COMPILER ITS NULL IM NULL CHECKING IT 
    }

    //helper function to seach for all tests matching student number and add them to a temp gradebook
    private Integer[] recParticipation(String studentNumber, TestMark current, Integer[] ret, Integer blacklist) {
        //end of list case
        if (current == null) {
            return ret;
        }

        //cond to add to array
        if (current.studentNumber.equals(studentNumber) && (current.mark != blacklist)) {
            Integer[] temp = new Integer[ret.length + 1];
            System.arraycopy(ret, 0, temp, 0, ret.length); //built in function to copy the old array over to the new larger one
            blacklist = current.number; //avoid duplicates
            temp[ret.length] = current.number;
            ret = temp;
        }
        //iterate
        return recParticipation(studentNumber, current.next, ret, blacklist);
    }

    public double studentAverage(String studentNumber) {
        //look for highest mark, should be the first instance of a new testnumber due to updateMark rules
        double count = countBestMarks(marks, studentNumber, 0, -1);
        if (count <= 0) {
            return 0;
        }
        return findBestMarks(marks, -1, 0, studentNumber) / count;
    }

    private double countBestMarks(TestMark current, String studentNumber, double count, Integer blacklist) {
        if (current == null) { //reached the end 
            return count;
        }
        if (current.number > blacklist && studentNumber.equals(current.studentNumber)) {
            return countBestMarks(current.next, studentNumber, ++count, current.number);
        }
        return countBestMarks(current.next, studentNumber, count, blacklist);
    }

    private double findBestMarks(TestMark current, Integer blacklist, double runningTotal, String studentNumber) {
        if (current == null) {
            return runningTotal;
        }
        if (current.number > blacklist && current.studentNumber.equals(studentNumber)) { //if > blacklist, new test number higher than all prev (since stored ascending acc to rules of gradebook)
            runningTotal += current.mark;
            //update blacklist to ensure no duplicate test results
            return findBestMarks(current.next, current.number, runningTotal, studentNumber);
        } else {
            //current is a duplicate test so move on
            return findBestMarks(current.next, blacklist, runningTotal, studentNumber);
        }
    }
}
