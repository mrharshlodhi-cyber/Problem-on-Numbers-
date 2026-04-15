import java.util.Scanner;

public class DuckSeries {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i=1;i<=n;i++){

            String num = String.valueOf(i);

            if(num.contains("0") && num.charAt(0)!='0'){
                System.out.print(i+" ");
            } sc.close();
        }
    }
}