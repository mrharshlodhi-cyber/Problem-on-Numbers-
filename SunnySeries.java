import java.util.Scanner;

public class SunnySeries {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i=1;i<=n;i++){

            int num = i + 1;
            int sq = (int)Math.sqrt(num);

            if(sq*sq == num){
                System.out.print(i+" ");
            }
        }
    }
}