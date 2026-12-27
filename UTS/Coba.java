import java.util.Scanner;

public class Coba {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan tahun (1900-2100): ");
        int tahun = input.nextInt();
        System.out.print("Masukkan nomor bulan (1-12): ");
        int bulan = input.nextInt();

   
        if (tahun < 1900 || tahun > 2100 || bulan < 1 || bulan > 12) {
            System.out.println("Data tidak valid");
            input.close();
            return;
        }

        boolean kabisat = (tahun % 400 == 0) || (tahun % 4 == 0 && tahun % 100 != 0);

        int jumlahHari;
        switch (bulan) {
            case 4,6,9,11:
                jumlahHari = 30;
                break;
            case 2:
                jumlahHari = kabisat ? 29 : 28;
                break;
            default: 
                jumlahHari = 31;
        }
        System.out.println("Tahun       : " + tahun);
        System.out.println("Bulan       : " + bulan);
        System.out.println("Jumlah hari : " + jumlahHari);
        System.out.println(kabisat ? "Tahun kabisat" : "Bukan tahun kabisat");

        input.close();
    }
}