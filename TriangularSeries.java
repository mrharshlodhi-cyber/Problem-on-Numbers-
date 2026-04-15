import java.util.Scanner;

public class TriangularSeries {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i=1;i<=n;i++){
            int t = i * (i + 1) / 2;
            System.out.print(t + " ");
        }

        sc.close();
    }
}