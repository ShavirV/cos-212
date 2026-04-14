
public class Main {

    
    public static void main(String[] args) {
        // Initialize system with 2 cities
        MetaCitySystem system = new MetaCitySystem(2);
        
        // 1. Test City and District Creation
        System.out.println("=== PHASE 1: City/District Setup ===");
        system.addCity(0, "Gotham", 3);
        system.addCity(1, "Metropolis", 2);
        
        // Add districts to Gotham
        system.getCity(0).addDistrict(0, "Downtown");
        system.getCity(0).addDistrict(1, "Uptown");
        system.getCity(0).addDistrict(2, "Industrial Zone");
        
        // Add districts to Metropolis
        system.getCity(1).addDistrict(0, "Business District");
        system.getCity(1).addDistrict(1, "Residential Sector");
        
        System.out.println(system.printSystem());
        
        // 2. Test Intra-City Utility Networks
        System.out.println("\n=== PHASE 2: Intra-City Connections ===");
        // Gotham power grid (fully connected)
        system.getCity(0).addUtilityConnection("POWER", 0, 1, 50);
        system.getCity(0).addUtilityConnection("POWER", 1, 2, 30);
        
        // Metropolis water system
        system.getCity(1).addUtilityConnection("WATER", 0, 1, 20);
        
        // Gotham transportation (one-way)
        system.getCity(0).addUtilityConnection("TRANSPORTATION", 0, 1, 15);
        system.getCity(0).addUtilityConnection("TRANSPORTATION", 1, 2, 10);
        
        System.out.println("Intra-city networks created:");
        System.out.println(system.getCity(0).printCity());
        
        // 3. Test Inter-City Connections
        System.out.println("\n=== PHASE 3: Inter-City Connections ===");
        system.getInterCityNetwork().addConnection(
            0, // Gotham
            1, // Metropolis
            2, // Gotham's Industrial Zone
            0, // Metropolis' Business District
            75 // Power line capacity
        );
        
        System.out.println("Inter-city connections:");
        System.out.println(system.getInterCityNetwork().printConnections(system.cities));
        
        // 4. Test Power Grid Analysis
        System.out.println("\n=== PHASE 4: Power Grid Analysis ===");
        System.out.println("Is power grid fully connected? " + 
            (system.isPowerGridConnected() ? "YES" : "NO"));
        
        System.out.println("Unreachable districts:");
        System.out.println(system.printUnreachableDistricts());
        
        // 5. Test Advanced Functionality
        System.out.println("\n=== PHASE 5: Advanced Tests ===");
        // Test blocked districts in DFS
        boolean[] blocked = {false, true, false}; // Block Uptown
        System.out.println("DFS with blocked districts:");
        System.out.println(system.getCity(0).dfsTransportWithBlocks(0, blocked));
        
        // Test Dijkstra's algorithm
        System.out.println("Shortest path times from Gotham Downtown:");
        System.out.println(MetaCity.printDistances(system.getCity(0), 0));
        
        // Test city coloring
        System.out.println("Intercity coloring:");
        System.out.println(system.getInterCityNetwork().colorIntercityWithBrelaz(system.cities));

        // 6. Test Invalid Input Handling
        System.out.println("\n=== PHASE 6: Invalid Input Tests, Added Myself ===");

        // Attempt to add city with null name
        try {
            system.addCity(0, null, 3);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected exception for null city name: " + e.getMessage());
        }

        // Attempt to add city with invalid number of districts
        try {
            system.addCity(0, "Ghost Town", -5);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected exception for negative district count: " + e.getMessage());
        }

        // Attempt to re-add city to occupied index
        try {
            system.addCity(0, "Duplicate City", 2);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected exception for already-filled city index: " + e.getMessage());
        }

        // Attempt to create a UtilityNetwork with an invalid type
        try {
            new UtilityNetwork("GAS", 3);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected exception for invalid utility type: " + e.getMessage());
        }

        // Attempt to create a UtilityNetwork with invalid district count
        try {
            new UtilityNetwork("POWER", -2);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected exception for negative district count in utility: " + e.getMessage());
        }

        // Attempt to add a utility connection with invalid district indices
        try {
            system.getCity(0).addUtilityConnection("POWER", 0, 5, 10); // out-of-bounds
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected exception for invalid district index: " + e.getMessage());
        }

        // Attempt to add a utility connection with zero weight
        try {
            system.getCity(1).addUtilityConnection("POWER", 0, 1, 0); // invalid weight
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected exception for invalid weight: " + e.getMessage());
        }

        // 7. Check global ID mappings
        System.out.println("\n=== PHASE 7: Global District ID Checks ===");
        System.out.println("Gotham:Downtown Global ID: " + system.getGlobalDistrictId(0, 0, "POWER")); // 0
        System.out.println("Gotham:Uptown Global ID: " + system.getGlobalDistrictId(0, 1, "POWER"));   // 1
        System.out.println("Metropolis:Business District Global ID: " + system.getGlobalDistrictId(1, 0, "POWER")); // 3

        // 8. Edge case: InterCity link to invalid district
        System.out.println("\n=== PHASE 8: Invalid Intercity Connections ===");
        try {
            system.getInterCityNetwork().addConnection(0, 1, 10, 0, 50); // Invalid from-district
        } catch (IllegalArgumentException | ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught expected exception for invalid intercity connection: " + e.getMessage());
        }

        System.out.println("\n=== END OF TESTS ===");
    }
    
}
