import java.util.Scanner;
public class menghitungTotal{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] namaMenu;
        int[] hargaBarang;
        int[] jumlahBarang;
        int totalBelanja = 0;
        int panjangData = 0;
        System.out.println("Masukkan jumlah yang ingin dibeli? :");
        panjangData = scanner.nextInt();
        scanner.nextLine();
        namaMenu = new String[panjangData];
        hargaBarang = new int[panjangData];
        jumlahBarang = new int[panjangData];

        for (int i = 0; i < panjangData; i++) {
            System.out.println("Masukkan nama menu ke - " + (i+1) + " : ");
            namaMenu[i] = scanner.nextLine();
            System.out.println("Masukkan harga barang ke - " + (i+1) + " : ");
            hargaBarang[i] = scanner.nextInt();
            System.out.println("Masukkan Jumlah barang : ");
            jumlahBarang[i] = scanner.nextInt();
            scanner.nextLine();
            totalBelanja += hargaBarang[i] * jumlahBarang[i];
        }

        if (totalBelanja >= 100000) {
            System.out.println("Anda Mendapatkan Diskon 10%");
            totalBelanja = totalBelanja - (totalBelanja * 10 / 100);
        } else if (totalBelanja >= 50000) {
            System.out.println("Anda Mendapatkan Diskon 5%");
            totalBelanja = totalBelanja - (totalBelanja * 5 / 100);
        } else {
            System.out.println("Anda Tidak Mendapatkan Diskon");
        }

        System.out.println("Total Belanja Anda : " + totalBelanja);
        scanner.close();

    }
}