package UTS;
import java.util.Scanner;
public class Konversi {
    public static void main(String[] args) {
        int option;
        double suhu, fahrenheit, celcius;
        
        Scanner input = new Scanner(System.in);
        
        System.out.println("===============Kalkulator Konversi=============");
        System.out.println("1. Celcius ke Fahrenheit");
        System.out.println("2. Fahrenheit ke Celcius");
        
        System.out.print("Pilihan anda: ");
        option = input.nextInt();

        System.out.print("Suhu anda: ");
        suhu = input.nextDouble();
    
        if (option == 1){
            fahrenheit = (suhu * 9.0 / 5.0) + 32;
            System.out.println("Hasil: " + fahrenheit + " Fahrenheit");
        }
        else if (option == 2){
            celcius = (suhu-32) * 5.0 / 9.0;
            System.out.println("Hasil: " + celcius + " Celcius");
        }
        else{
            System.out.println("Pilihan anda tidak Valid");
        }
    }
}
