import java.util.Scanner;

public class GPSeries {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int a = 2;   // first term
        int r = 2;   // common ratio

        for(int i=1;i<=n;i++){
            System.out.print(a + " ");
            a = a * r;
        }

        sc.close();
    }
}