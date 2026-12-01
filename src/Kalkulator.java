public class Kalkulator {
    public static int suma(int a, int b){
        return a+b;
    }

    public static double podziel(int a, int b){
        return a/b;
    }
    public static boolean czyPierwsza(int liczba){
        for (int i = 2; i<liczba; i++){
            if(liczba % i == 0){
                return false;
            }
        }
        return true;
    }
}
