import java.util.Scanner;

public class AutomorphicSeries {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i=1;i<=n;i++){

            int sq = i * i;

            if(sq % 10 == i % 10){
                System.out.print(i+" ");
            }
        }
    }
}