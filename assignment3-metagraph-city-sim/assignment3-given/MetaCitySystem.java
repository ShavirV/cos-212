public class MetaCitySystem {

    public MetaCity[] cities;
    private InterCityNetwork interCityNetwork;

    public MetaCitySystem(int numCities) {

    }

    public void addCity(int index, String name, int numDistricts) {

    }

    public MetaCity getCity(int index) {
    }

    public InterCityNetwork getInterCityNetwork() {
    }

    public int getGlobalDistrictId(int cityIndex, int districtIndex, String utilityType) {

    }

    public boolean isPowerGridConnected() {

    }

    private void dfs(int node, int[][] matrix, boolean[] visited) {

    }

    public int[][] buildCombinedPowerMatrix() {

    }

    // DO NOT EDIT THE CODE BELOW AS IT WILL NEGATIVELY IMPACT YOUR MARKS

    private String getDistrictName(int globalId, String utilityType) {
        int offset = 0;
        for (MetaCity city : cities) {
            int numDistricts = city.getUtilityNetwork(utilityType).getNumDistricts();
            if (globalId < offset + numDistricts) {
                return city.getName() + ":" + city.getDistrict(globalId - offset).getName();
            }
            offset += numDistricts;
        }
        return "Unknown District ID: " + globalId;
    }

    // DO NOT EDIT THIS METHOD AS IT WILL NEGATIVELY IMPACT YOUR MARKS
    public String printUnreachableDistricts() {
        int[][] matrix = buildCombinedPowerMatrix();
        boolean[] visited = new boolean[matrix.length];
        dfs(0, matrix, visited);

        StringBuilder result = new StringBuilder();
        result.append("\nUnreachable districts:\n");
        boolean allConnected = true;
        for (int i = 0; i < visited.length; i++) {
            if (!visited[i]) {
                result.append("- ").append(getDistrictName(i, "POWER")).append("\n");
                allConnected = false;
            }
        }
        if (allConnected) {
            result.append("(All districts are reachable)\n");
        }
        return result.toString();
    }

    // DO NOT EDIT THE CODE BELOW AS IT WILL NEGATIVELY IMPACT YOUR MARKS
    public String printSystem() {
        StringBuilder result = new StringBuilder();

        result.append("==== METACITY SYSTEM OVERVIEW ====\n");

        // Append each city's details
        for (int i = 0; i < cities.length; i++) {
            if (cities[i] != null) {
                result.append("\n");
                result.append(cities[i].printCity()); // Append the city's string representation
            }
        }

        // Append intercity connections
        result.append("\n==== INTERCITY CONNECTIONS ====\n");
        result.append(interCityNetwork.printConnections(cities));

        return result.toString();
    }

}
