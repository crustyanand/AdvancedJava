import java.util.*;

public class Problem8_ParkingLotOpenAddressing {

    static class ParkingLot {

        String[] table;
        int capacity;

        ParkingLot(int capacity) {
            this.capacity = capacity;
            table = new String[capacity];
        }

        private int hash(String plate) {
            return Math.abs(plate.hashCode()) % capacity;
        }

        public void parkVehicle(String plate) {

            int index = hash(plate);
            int probes = 0;

            while (table[index] != null) {

                probes++;
                index = (index + 1) % capacity;
            }

            table[index] = plate;

            System.out.println("Vehicle " + plate +
                    " parked at spot " + index +
                    " (" + probes + " probes)");
        }

        public void exitVehicle(String plate) {

            for (int i = 0; i < capacity; i++) {

                if (plate.equals(table[i])) {

                    table[i] = null;

                    System.out.println("Vehicle " + plate + " exited from spot " + i);
                    return;
                }
            }

            System.out.println("Vehicle not found.");
        }

        public void getStatistics() {

            int occupied = 0;

            for (String s : table) {
                if (s != null) occupied++;
            }

            double occupancy = (occupied * 100.0) / capacity;

            System.out.println("Occupancy: " + String.format("%.2f", occupancy) + "%");
        }
    }

    public static void main(String[] args) {

        ParkingLot lot = new ParkingLot(20);

        lot.parkVehicle("ABC-1234");
        lot.parkVehicle("ABC-1235");
        lot.parkVehicle("XYZ-9999");

        lot.exitVehicle("ABC-1234");

        lot.getStatistics();
    }
}