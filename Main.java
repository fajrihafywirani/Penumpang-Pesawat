public class Main {
    public static void main(String[] args) {
        Flight flightGA800 = new Flight();

        System.out.println("--- Proses Penambahan ---");
        flightGA800.addPassenger("Alvin");
        flightGA800.addPassenger("Bella");
        flightGA800.addPassenger("Charles");
        flightGA800.addPassenger("Diana");
        flightGA800.displayPassengers();

        System.out.println("\n--- Proses Penghapusan ---");
        
        // Menghapus penumpang di tengah
        flightGA800.removePassenger("Charles");
        
        // Menghapus head
        flightGA800.removePassenger("Alvin");

        // Mencoba menghapus penumpang yang tidak ada
        flightGA800.removePassenger("Elsa"); 
        
        // Menghapus tail
        flightGA800.removePassenger("Diana"); 

        flightGA800.displayPassengers();
        
        // Menghapus sisa penumpang terakhir (Bella)
        flightGA800.removePassenger("Bella");
        flightGA800.displayPassengers();
    }
}