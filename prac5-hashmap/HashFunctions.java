public abstract class HashFunctions {
    public abstract int hash(String input);

    public boolean invalidInput(String input){
        if (input.isEmpty()) return false;
        
        String[] split = input.split("-");
        return (input.isEmpty() || split.length!=3 || input.length()!=14);
    }
    
}
