public class foreach {
    // Contoh penggunaan foreach untuk array
    public static void main(String[] args) {
        String[] namaBuah = {"Apel", "Pisang", "Jeruk", "Mangga"};

        System.out.println("Daftar Buah:");
        for (String buah : namaBuah) {
            System.out.println(buah);
        }
    }
}
