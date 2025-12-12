public class Flight {
    // Penumpang pertama (head)
    private Passenger head;
    // Penumpang terakhir (tail)
    private Passenger tail;

    /**
     * Constructor untuk Flight.
     */
    public Flight() {
        this.head = null;
        this.tail = null;
    }

    /**
     * Menambah penumpang baru di akhir daftar.
     * @param name Nama penumpang yang akan ditambahkan.
     */
    public void addPassenger(String name) {
        Passenger newPassenger = new Passenger(name);

        if (this.head == null) {
            // Jika daftar kosong, penumpang baru menjadi head dan tail
            this.head = newPassenger;
            this.tail = newPassenger;
            System.out.println("✅ Ditambahkan: " + name + " (Penumpang pertama)");
        } else {
            // Jika tidak kosong, tambahkan setelah tail saat ini dan jadikan tail baru
            this.tail.setNext(newPassenger);
            this.tail = newPassenger;
            System.out.println("✅ Ditambahkan: " + name);
        }
    }

    /**
     * Menghapus penumpang dari daftar berdasarkan nama.
     * @param name Nama penumpang yang akan dihapus.
     */
    public void removePassenger(String name) {
        Passenger current = this.head;
        Passenger previous = null;

        // Kasus 1: Daftar kosong
        if (current == null) {
            System.out.println("❌ Gagal Hapus: Daftar penumpang kosong.");
            return;
        }

        // Kasus 2: Penumpang yang dihapus adalah head
        if (current.getName().equals(name)) {
            this.head = current.getNext(); // Head baru adalah penumpang berikutnya
            if (this.head == null) {
                this.tail = null; // Jika daftar jadi kosong, tail juga null
            }
            System.out.println("🗑️ Dihapus: " + name + " (Head)");
            return;
        }

        // Kasus 3: Cari di tengah atau di akhir
        while (current != null && !current.getName().equals(name)) {
            previous = current;
            current = current.getNext();
        }

        // Jika current bukan null, berarti penumpang ditemukan
        if (current != null) {
            previous.setNext(current.getNext()); // Lewati current
            
            // Jika current yang dihapus adalah tail
            if (current == this.tail) {
                this.tail = previous;
            }
            System.out.println("🗑️ Dihapus: " + name);
        } else {
            // Jika current adalah null, berarti penumpang tidak ditemukan
            System.out.println("❌ Gagal Hapus: Penumpang dengan nama '" + name + "' tidak ditemukan.");
        }
    }

    /**
     * Menampilkan semua penumpang dalam daftar secara berurutan.
     */
    public void displayPassengers() {
        Passenger current = this.head;
        int count = 1;

        System.out.println("\n--- ✈️ DAFTAR PENUMPANG ✈️ ---");

        if (current == null) {
            System.out.println("Daftar penumpang kosong.");
        } else {
            while (current != null) {
                System.out.println(count + ". " + current.getName());
                current = current.getNext();
                count++;
            }
        }
        System.out.println("---------------------------------");
    }
}