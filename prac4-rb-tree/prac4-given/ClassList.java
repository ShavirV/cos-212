public class ClassList {
    public ClassListNode root;

    public ClassList() {
        root = null;
    }

    public ClassList(String input) {
        root = ClassListUtility.createFromStr(input);
    }

    @Override
    public String toString() {
        return ClassListUtility.toString(this);
    }

    public ClassListNode findPerson(String fullName) {
    }

    public void addPerson(String fullName) {
    }

    public void removePerson(String fullName) {
    }

}
