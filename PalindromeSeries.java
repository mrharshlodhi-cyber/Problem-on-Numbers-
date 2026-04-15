import java.util.Scanner;

public class PalindromeSeries {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i=1;i<=n;i++){

            int temp = i;
            int rev = 0;

            while(temp>0){
                int d = temp % 10;
                rev = rev*10 + d;
                temp = temp/10;
            }

            if(rev == i){
                System.out.print(i+" ");
                sc.close();
            }
        }
    }
}