import java.util.*;

public class Problem2_FlashSaleInventory {

    static class InventorySystem {

        private HashMap<String, Integer> inventory = new HashMap<>();
        private HashMap<String, Queue<Integer>> waitingList = new HashMap<>();

        public void addProduct(String product, int stock) {
            inventory.put(product, stock);
            waitingList.put(product, new LinkedList<>());
        }

        public void checkStock(String product) {
            System.out.println(product + " → " + inventory.get(product) + " units available");
        }

        public void purchaseItem(String product, int userId) {

            int stock = inventory.get(product);

            if (stock > 0) {
                inventory.put(product, stock - 1);
                System.out.println("User " + userId + " purchase SUCCESS. Remaining: " + (stock - 1));
            } else {
                Queue<Integer> queue = waitingList.get(product);
                queue.add(userId);
                System.out.println("User " + userId + " added to waiting list. Position: " + queue.size());
            }
        }
    }

    public static void main(String[] args) {

        InventorySystem system = new InventorySystem();

        system.addProduct("IPHONE15_256GB", 5);

        system.checkStock("IPHONE15_256GB");

        for (int i = 1; i <= 10; i++) {
            system.purchaseItem("IPHONE15_256GB", i);
        }
    }
}