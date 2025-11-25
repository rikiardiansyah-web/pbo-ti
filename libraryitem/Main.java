import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        LibraryItem[] items = {
            new Book("Clean Code", 2008, "Robert C. Martin"),
            new Magazine("National Geographic", 2023, "Edisi Februari"),
            new DigitalMedia("Data Science Series", 2021, 1500, "PDF")
        };

        System.out.println("=== Sistem Perpustakaan ===");
        System.out.println("\nDaftar Item:");

        for (int i = 0; i < items.length; i++) {
            System.out.print((i + 1) + ". ");
            items[i].showInfo();
            System.out.println();
        }

        System.out.print("Pilih item (1/2/3): ");
        int pilihan = input.nextInt();
        System.out.println();

        if (pilihan < 1 || pilihan > 3) {
            System.out.println("Pilihan tidak valid.");
            return;
        }

        LibraryItem selectedItem = items[pilihan - 1];
        Borrowable actionItem = (Borrowable) selectedItem;

        System.out.println("Aksi:");
        System.out.println("1. Pinjam");
        System.out.println("2. Kembalikan");
        System.out.print("Masukkan pilihan: ");
        int aksi = input.nextInt();

        System.out.println();

        if (aksi == 1) {
            actionItem.borrow();
        } else if (aksi == 2) {
            actionItem.returnItem();
        } else {
            System.out.println("Aksi tidak valid.");
        }
    }
}
