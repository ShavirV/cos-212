public class TertiaryHash extends HashFunctions {
    private int divisor;

    public TertiaryHash(int divisor) {
       this.divisor = divisor;
    }

    public int hash(String input) {
        if (input == null || input.isEmpty()) return 0;
        try {
            return Math.abs(Integer.parseInt(input) % divisor);
        } catch (Exception e) {
            return 0;
        }
    }
  
}