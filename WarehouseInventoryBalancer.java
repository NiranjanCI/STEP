public class WarehouseInventoryBalancer {

    // Method to analyze inventory
    static void analyzeInventory(int[] sectionA, int[] sectionB) {

        int totalA = 0;
        int totalB = 0;

        // Calculate totals
        for (int i = 0; i < sectionA.length; i++) {
            totalA += sectionA[i];
            totalB += sectionB[i];
        }

        // Assume first element is the highest
        int highest = sectionA[0];
        String section = "Section A";
        int itemIndex = 0;

        // Check Section A
        for (int i = 0; i < sectionA.length; i++) {
            if (sectionA[i] > highest) {
                highest = sectionA[i];
                section = "Section A";
                itemIndex = i;
            }
        }

        // Check Section B
        for (int i = 0; i < sectionB.length; i++) {
            if (sectionB[i] > highest) {
                highest = sectionB[i];
                section = "Section B";
                itemIndex = i;
            }
        }

        // Print totals
        System.out.println("Section A Total: " + totalA);
        System.out.println("Section B Total: " + totalB);

        // Print balance status
        if (totalA == totalB)
            System.out.println("Status: Balanced");
        else
            System.out.println("Status: Not Balanced");

        // Print highest quantity
        System.out.println("Highest Quantity: " + highest +
                " (" + section + ", Item " + (itemIndex + 1) + ")");
    }

    public static void main(String[] args) {

        int[] sectionA = {20, 15, 30};
        int[] sectionB = {25, 10, 30};

        analyzeInventory(sectionA, sectionB);
    }
}