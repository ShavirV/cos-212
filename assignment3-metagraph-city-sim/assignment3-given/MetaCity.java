import java.util.Arrays;

public class MetaCity {
    private String name;
    private District[] districts;
    private UtilityNetwork[] utilityNetworks;
    boolean[] blockedDistricts;

    public MetaCity(String name, int numDistricts) {

    }

    public void addDistrict(int index, String name) {

    }

    public void addUtilityConnection(String utilityType, int from, int to, int weight) {

    }

    public String getName() {
    }

    public District getDistrict(int index) {
    }

    public District[] getDistricts() {
    }

    public UtilityNetwork getUtilityNetwork(String type) {

    }

    public String dfsTransportWithBlocks(int startDistrict, boolean[] blockedDistricts) {

    }

    public int[] dijkstraTransport(int startDistrict) {

    }

    
//DO NOT ALTER THIS METHOD AS IT WILL NEGATIVELY IMPACT YOUR MARKS
    public static String printDistances(MetaCity city, int startDistrict) {
        int[] distances = city.dijkstraTransport(startDistrict); // Use dijkstraTransport inherently
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < distances.length; i++) {
            String districtName = city.getDistrict(i).getName();
            if (distances[i] == Integer.MAX_VALUE) {
                result.append(String.format("%-20s: Unreachable\n", districtName));
            } else {
                result.append(String.format("%-20s: %d minutes\n", districtName, distances[i]));
            }
        }
        return result.toString();
    }

    //DO NOT ALTER THIS METHOD AS IT WILL NEGATIVELY IMPACT YOUR MARKS
    public String printCity() {
        StringBuilder result = new StringBuilder();
        result.append("---- METACITY: ").append(name).append(" ----\n");
        result.append("Districts:\n");

        for (int i = 0; i < districts.length; i++) {
            if (districts[i] != null) {
                result.append("  ").append(i).append(": ").append(districts[i].getName()).append("\n");
            }
        }

        // Append each utility network
        for (UtilityNetwork network : utilityNetworks) {
            result.append("\n").append(network.getType()).append(" Network:\n");
            result.append(network.printNetwork());
        }

        return result.toString();
    }
}