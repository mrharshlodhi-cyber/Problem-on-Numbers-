import java.util.Scanner;

public class SpySeries {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i=1;i<=n;i++){

            int temp=i;
            int sum=0, prod=1;

            while(temp>0){
                int d=temp%10;
                sum+=d;
                prod*=d;
                temp/=10;
            }

            if(sum==prod){
                System.out.print(i+" ");
            }
        }
    }
}