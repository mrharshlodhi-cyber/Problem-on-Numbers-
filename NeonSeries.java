import java.util.Scanner;

public class NeonSeries {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i=1;i<=n;i++){

            int sq = i*i;
            int sum = 0;

            while(sq>0){
                sum += sq%10;
                sq/=10;
            }

            if(sum == i){
                System.out.print(i+" ");
            }
        }
    }
}