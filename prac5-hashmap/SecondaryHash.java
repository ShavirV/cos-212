public class SecondaryHash extends HashFunctions {

    public SecondaryHash() {
    }


    public int hash(String input) {
        try {
            //replace all non digits with empty
            Integer in = Integer.parseInt(input);
            in *= in;
            //back to string to extract middle without math
            String squared = in.toString();
            squared = squared.substring((squared.length()-4)/2, (squared.length()-4)/2 + 4);
            return Integer.parseInt(squared);
        } catch (Exception e) {
            return 0;
        }
    }
}