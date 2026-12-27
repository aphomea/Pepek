import java.util.Scanner;
public class Tahun {
    public static void main(String[] args) {
        int tahun, bulan, hari;
        String keterangan;
        Scanner input = new Scanner(System.in);

        hari = 0;
        keterangan = "";

        System.out.print("Tahun: ");
        tahun = input.nextInt();

        System.out.print("Bulan: ");
        bulan = input.nextInt();

        if((tahun <= 2100 && tahun >= 1900) && (bulan <= 12 && bulan >= 1)){
            if(tahun % 400 == 0 || (tahun % 4 == 0 && tahun % 100 != 0)){
                keterangan = "Tahun Kabisat";
            }
            else{
                keterangan = "Bukan Tahun Kabisat";
            }

            if(bulan == 1 || bulan == 3 || bulan == 5 || bulan == 7 || bulan == 8 || bulan == 10 || bulan == 12){
                hari = 31;
            }
            else if(bulan == 4 || bulan == 6 || bulan == 9 || bulan == 11){
                hari = 30;
            }
            else if(bulan == 2 && keterangan == "Tahun Kabisat"){
                hari = 29;
            }
            else if(bulan == 2 && keterangan == "Bukan Tahun Kabisat"){
                hari = 28;
            }
            System.out.println("Jumlah hari pada bulan " + bulan + " tahun " + tahun + " adalah " + hari + " hari" + " dan " + keterangan);
        }    
        else{
            System.out.println("Tidak Valid");
        }
    }
}