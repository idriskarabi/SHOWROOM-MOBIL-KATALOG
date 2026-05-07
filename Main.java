import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("=== SHOWROOM MOBIL MODERN ===");
        System.out.println("1. Super Car");
        System.out.println("2. Family Car");

        System.out.print("Pilih jenis mobil: ");
        int pilihan = input.nextInt();

        if (pilihan == 1) {
            System.out.println("Kamu memilih Super Car");
        } else if (pilihan == 2) {
            System.out.println("Kamu memilih Family Car");
        } else {
            System.out.println("Pilihan tidak tersedia");
        }

        input.close();
    }
}