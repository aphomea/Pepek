import java.util.Scanner;
public class Parkir {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int biaya_parkir;
        String jenis_kendaraan;

        jenis_kendaraan = "";
        biaya_parkir = 0;
        int PARKIR_MOTOR_TETAP = 4000;
        int PARKIR_MOBIL_TETAP = 8000;

        int PARKIR_MOTOR = 2000;
        int PARKIR_MOBIL = 4000;

        System.out.print("Jenis Kendaraan: ");
        String kendaraan = input.nextLine();

        System.out.print("Lama Parkir: ");
        int lama_parkir = input.nextInt();

        if(lama_parkir > 0 && lama_parkir <25){
            if(kendaraan.equalsIgnoreCase("Motor")){
                jenis_kendaraan = "Motor";
            }
            else if(kendaraan.equalsIgnoreCase("Mobil")){
                jenis_kendaraan = "Mobil";

            }
            else{
                System.out.println("Data Tidak Valid");
            }

            if(lama_parkir > 0 && lama_parkir <= 2){
                if (jenis_kendaraan.equals("Motor")){
                    biaya_parkir = PARKIR_MOTOR_TETAP;
                }
                else if (jenis_kendaraan.equals("Mobil")){
                    biaya_parkir = PARKIR_MOBIL_TETAP;
                }
            }
            else{
                if (jenis_kendaraan.equals("Motor")){
                    biaya_parkir = PARKIR_MOTOR_TETAP + (lama_parkir - 2) * PARKIR_MOTOR;
                    if (biaya_parkir > 15000){
                        biaya_parkir = 15000;
                    }
                }
                else if (jenis_kendaraan.equals("Mobil")){
                    biaya_parkir = PARKIR_MOBIL_TETAP + (lama_parkir - 2) * PARKIR_MOBIL;
                    if (biaya_parkir > 30000){
                        biaya_parkir = 30000;
                    }
                }
            }

        }
        else{
            System.out.println("Data Tidak Valid");
        }
        System.out.println("Jenis Kendaraan: " + jenis_kendaraan);
        System.out.println("Lama Parkir: " + lama_parkir + " Jam");
        System.out.println("Biaya Parkir: Rp. " + biaya_parkir);
        
    }
}
