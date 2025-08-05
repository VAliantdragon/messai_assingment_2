import java.util.Arrays;
import java.util.Scanner;

public class ArrayTask {
    public static void main(String[] args) {

        Scanner cs=new Scanner(System.in);
        System.out.println("enter the number of scores");
        int n=cs.nextInt();

        System.out.println("Score: ");
        int a[]=new int[n];

        int sum=0;

        for(int i=0;i<n;i++){
            a[i]=cs.nextInt();
            sum+=a[i];
        }

        Arrays.sort(a);
        System.out.println("min score: "+a[0]);
        System.out.println("max score: "+a[n-1]);
        System.out.println("avg score: "+(sum/n));


        System.out.println("enter 3 numbers");
        sum=0;
        for(int i=0;i<3;i++){
            int num=cs.nextInt();
            sum+=num;
        }

        System.out.println("avg value: "+sum/3);


        for(int i=1;i<=3;i++){
            for(int j=1;j<=3;j++) {
                int product = i * j;

                System.out.print(product + " ");
            }
            System.out.println();
        }

    }




}
