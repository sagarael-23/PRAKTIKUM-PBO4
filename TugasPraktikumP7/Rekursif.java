public class Rekursif {

    static int faktorial(int n) {
        if (n <= 1) {
            return 1;                  
        }
        return n * faktorial(n - 1);  
    }

    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            System.out.println(i + "! = " + faktorial(i));
        }
    }
}