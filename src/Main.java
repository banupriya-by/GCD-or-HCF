import java.util.Scanner;

public class Main {

    public  int gcd(int num1, int num2){
        if(num1==0){
            return  num1;
        }

        if(num2==0){
            return  num2;
        }

        if(num1==num2){
            return  num1;
        }

        if(num1>num2)
            return gcd(num1-num2, num2);
        return gcd(num1, num2-num1);
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter first number : ");
        int num1 = scanner.nextInt();

        System.out.println("Enter second number : ");
        int num2 = scanner.nextInt();

        Main main=new Main();

        int gcd=main.gcd(num1,num2);

        System.out.println("GCD or HCF : "+gcd);


    }
}