import java.util.ArrayList;
import java.util.Scanner;

class Menu {
    String nama;
    double harga;

    public Menu(String nama, double harga) {
        this.nama = nama;
        this.harga = harga;
    }
}

class Pesanan {
    Menu menu;
    int jumlah;

    public Pesanan(Menu menu, int jumlah) {
        this.menu = menu;
        this.jumlah = jumlah;
    }

    public double hitungTotal() {
        double total = menu.harga * jumlah ;
        return total;
    }
}

public class NotaRestoran {
    public static void tampilkanNota(ArrayList<Pesanan> daftarPesanan) {
        System.out.println("\n=== NOTA PEMESANAN ===");
        double totalHarga = 0;

        for (Pesanan p : daftarPesanan) {
            double subtotal = p.hitungTotal();
            System.out.println(p.menu.nama + " x" + p.jumlah + " = Rp" + subtotal);
            totalHarga += subtotal;
        }

        System.out.println("----------------------");
        System.out.println("Total Bayar: Rp" + totalHarga);
        System.out.println("Terima kasih telah memesan di Restoran Makmur!");
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Menu> daftarMenu = new ArrayList<>();
        ArrayList<Pesanan> daftarPesanan = new ArrayList<>();

        daftarMenu.add(new Menu("Nasi Goreng", 15000));
        daftarMenu.add(new Menu("Mie Goreng", 13000));
        daftarMenu.add(new Menu("Es Teh", 5000));

        System.out.println("=== DAFTAR MENU RESTORAN ===");
        for (int i = 0; i < daftarMenu.size(); i++) {
            System.out.println((i + 1) + ". " + daftarMenu.get(i).nama + " - Rp" + daftarMenu.get(i).harga);
        }

        char lanjut;
        do {
            System.out.print("Pilih nomor menu: ");
            int pilih = input.nextInt();
            System.out.print("Jumlah pesanan: ");
            int jumlah = input.nextInt();

            daftarPesanan.add(new Pesanan(daftarMenu.get(pilih - 1), jumlah));

            System.out.print("Tambah pesanan lain? (y/n): ");
            lanjut = input.next().charAt(0);
        } while (lanjut == 'y' || lanjut == 'Y');

        System.out.println("\n=== NOTA PEMESANAN ===");
        double totalHarga = 0;
        for (Pesanan p : daftarPesanan) {
            double subtotal = p.hitungTotal();
            System.out.println(p.menu.nama + " x" + p.jumlah + " = Rp" + subtotal);
            totalHarga += subtotal;
        }

        System.out.println("----------------------");
        System.out.println("Total Bayar: Rp" + totalHarga);
        input.close();
    }
}
