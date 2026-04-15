import java.util.Scanner;

public class MagicSeries {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i=1;i<=n;i++){

            int sum=i;

            while(sum>9){
                int temp=sum;
                sum=0;

                while(temp>0){
                    sum+=temp%10;
                    temp/=10;
                }
            }

            if(sum==1){
                System.out.print(i+" ");
            }
        }
    }
}