public class Pow {
    static double pow(int a, int b) {
        if (b == 0)
            return 1;
        if (b < 0)
            return 1.0 / pow(a, -b);
        return a * pow(a, b - 1); 
    }

    public static void main(String[] args) {
        System.out.println(pow(2, -3));
        System.out.println(pow(2, 0));
        System.out.println(pow(3, 3));
    }    
}
