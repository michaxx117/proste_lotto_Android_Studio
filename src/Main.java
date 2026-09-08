import java.util.ArrayList;
import java.util.HashSet;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        //wylosuj 10 liczb z zakresu 1 do 15, bez powtorzen
        //zbior
        HashSet<Integer> zbiorLiczbLosowych = new HashSet<>();
        //zbior elementy bez powtorzen nieindeksowane
        Random random = new Random();
        int liczba;

        int i = 0;
        while (zbiorLiczbLosowych.size()<10) {
            liczba = random.nextInt(15) + 1;
        }
        //wypisz wylosowane liczby na ekranie
        System.out.println("Lista liczb losowych");
        System.out.println(zbiorLiczbLosowych);



    }
}