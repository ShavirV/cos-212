public class PrimaryHash extends HashFunctions {
    public PrimaryHash() {
    }

    //boundary folding hash function that accepts strings xxxx-xxxx-xxxx
    //input validator in the parent class, use it for all hashes
    public int hash(String input) {
        //handle invalid input
        if (invalidInput(input)){
            return -1;
        }
        //split and fold
        String[] splitStr = input.split("-");
        int[] split = new int[3];
        //convert to int
        for (int i = 0; i < split.length; i++){
            split[i] = Integer.parseInt(splitStr[i]);
        }
        //reverse the middle part of the input
        int reversed = 0;    
        while (split[1] != 0) {
            reversed = reversed * 10 + split[1] % 10;
            split[1] = split[1] / 10;
        }
        split[1] = reversed;

        int sum = split[0] + split[1] + split[2];
        return sum; //idk if i mod here or somewhere else



    }
}