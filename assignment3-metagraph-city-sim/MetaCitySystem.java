public class MetaCitySystem {

    public MetaCity[] cities;
    private InterCityNetwork interCityNetwork;

    public MetaCitySystem(int numCities) {
        this.cities = new MetaCity[numCities];
        this.interCityNetwork = new InterCityNetwork(numCities);
    }

    public void addCity(int index, String name, int numDistricts) {
        if (index < 0 || index >= cities.length || cities[index] != null){
             throw new IllegalArgumentException("Index out of bounds for cities array.");
        }

        if (name == null){
            throw new IllegalArgumentException("City name cannot be null or empty.");
        }

        if (numDistricts <= 0){
            throw new IllegalArgumentException("Number of districts must be greater than zero.");
        }

        //add the city to the cities array
        this.cities[index] = new MetaCity(name, numDistricts);
    }

    public MetaCity getCity(int index) {
        if (index > cities.length){
            return null;
        }
        return cities[index];
    }

    public InterCityNetwork getInterCityNetwork() {
        return interCityNetwork;
    }

    public int getGlobalDistrictId(int cityIndex, int districtIndex, String utilityType) {
        //this is confusing
        //get the index of the passed in district
        //assume valid input
        int index = 0;
        for (int i = 0; i < cityIndex; i++){
            index += cities[i].getDistricts().length;
        }
        //now have the number of districts before this city
        //just add the district index
        return index + districtIndex;
    }

    public boolean isPowerGridConnected() {
        int[][] matrix = buildCombinedPowerMatrix();
        boolean[] visited = new boolean[matrix.length];
        dfs(0, matrix, visited);
        
        for (boolean v : visited) {
            if (!v) return false;
        }
        return true;
    }
    
    
    private void dfs(int node, int[][] matrix, boolean[] visited) {
        visited[node] = true;
        for (int i = 0; i < matrix.length; i++) {
            if (matrix[node][i] > 0 && !visited[i]) {
                dfs(i, matrix, visited);
            }
        }
    }

    //merges power grid matrices as far as I can decipher
    public int[][] buildCombinedPowerMatrix() {
        //1: size will be == the last district in the last city
        int size = 0;
        for (MetaCity city : cities) {
            size += city.getUtilityNetwork("POWER").getNumDistricts();
        }
        
        //2: initialise the global matrix
        int[][] matrix = new int[size][size];

        //3: fill intracity blocks (copy paste from each districts matrix, just get global id rather than local id)
        int offset = 0; //num to add to local id
        for (MetaCity city : cities){
            int[][] localMatrix = city.getUtilityNetwork("POWER").getAdjacencyMatrix();
            int numDistricts = localMatrix.length;

            //copy over local matrix data to global matrix, factor in offset
            for (int i = 0; i < numDistricts; i++){
                for (int j = 0; j < numDistricts; j++){
                    if (localMatrix[i][j] > 0){
                        matrix[offset+i][offset+j] = localMatrix[i][j]; //think global index could also be used
                    }
                }
            }
            offset += numDistricts; //increase offset by number of districts in this city
        }

        //4: add intercity connections from the intercitynetwork
        InterCityNetwork.Node[] adjList = this.interCityNetwork.getAdjacencyList();

        for (int fromCity = 0; fromCity < adjList.length; fromCity++){
            InterCityNetwork.Node node = adjList[fromCity];

            while (node != null){
                //get the global ids of the connections stored in intercitynetwork
                int fromGlobal = getGlobalDistrictId(fromCity, node.sourceDistrict, "POWER");
                int toGlobal = getGlobalDistrictId(node.targetCity, node.targetDistrict, "POWER");

                //add to the matrix at global converted indices
                matrix[fromGlobal][toGlobal] = node.weight;
                matrix[toGlobal][fromGlobal] = node.weight; //because undirected graph for power

                node = node.next;
            }

        }
        return matrix;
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
