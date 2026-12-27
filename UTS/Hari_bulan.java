import java.util.Scanner;
public class Hari_bulan {
    public static void main(String[] args) {
        int tahun, bulan;
        String tanggal, keterangan;
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Tahun(1900-2100): ");
        tahun = input.nextInt();

        System.out.print("Masukkan Bulan(1-12): ");
        bulan = input.nextInt();
        
        if (tahun <= 2100 && tahun >= 1900){
            if (bulan <= 12 && bulan >= 1){
                if(bulan == 1 || bulan == 3 || bulan == 5 || bulan == 7|| bulan == 8|| bulan == 10 || bulan ==12){
                    if(tahun % 400 == 0 || tahun % 4 == 0 && tahun % 100 != 0){
                        tanggal = "31";
                        keterangan = "Tahun Kabisat";
                        System.out.println(tahun +","+ bulan +","+ tanggal +","+ keterangan);  
                    }
                    else{
                        tanggal = "31";
                        keterangan = "Bukan Tahun Kabisat";
                        System.out.println(tahun +","+ bulan +","+ tanggal +","+ keterangan);  
                    }
                }
                else if(bulan == 4|| bulan == 6|| bulan == 9|| bulan == 11){
                        if(tahun % 400 == 0 || tahun % 4 == 0 && tahun % 100 != 0){
                        tanggal = "30";
                        keterangan = "Tahun Kabisat";
                        System.out.println(tahun +","+ bulan +","+ tanggal +","+ keterangan);  
                        }
                        else{
                            tanggal = "30";
                            keterangan = "Bukan Tahun Kabisat";
                            System.out.println(tahun +","+ bulan +","+ tanggal +","+ keterangan);  
                        }
                    }
                else if(bulan == 2){
                    if(tahun % 400 == 0 || tahun % 4 == 0 && tahun % 100 != 0){
                        tanggal = "29";
                        keterangan = "Tahun Kabisat";
                        System.out.println(tahun +","+ bulan +","+ tanggal +","+ keterangan);  
                    }
                    else{
                        tanggal = "28";
                        keterangan = "Bukan Tahun Kabisat";
                        System.out.println(tahun +","+ bulan +","+ tanggal +","+ keterangan);  
                    }
                }

                else{
                    System.out.println("Data tidak valid");
                }
            }
            else{
                System.out.println("Data Tidak Valid");
            }
        }
        else{
            System.out.println("Data tidak valid");
        }
    }
}
