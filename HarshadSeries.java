import java.util.Scanner;

public class HarshadSeries {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i=1;i<=n;i++){

            int temp = i;
            int sum = 0;

            while(temp>0){
                sum += temp%10;
                temp /= 10;
            }

            if(i % sum == 0){
                System.out.print(i+" ");
            }
        }
    }
}