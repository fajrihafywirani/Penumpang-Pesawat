public class Passenger {
    // Atribut untuk menyimpan nama penumpang
    private String name;
    
    // Atribut untuk menunjuk ke penumpang berikutnya dalam daftar
    private Passenger next;

    /**
     * Constructor untuk membuat objek Passenger baru.
     * @param name Nama dari penumpang.
     */
    public Passenger(String name) {
        this.name = name;
        this.next = null; // Awalnya, penumpang berikutnya adalah null
    }

    // --- Getters dan Setters ---

    public String getName() {
        return name;
    }

    public Passenger getNext() {
        return next;
    }

    public void setNext(Passenger next) {
        this.next = next;
    }
}