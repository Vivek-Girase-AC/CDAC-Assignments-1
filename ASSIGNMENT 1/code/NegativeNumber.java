import java.util.Scanner;
public class NegativeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("The the number: ");
        int num = sc.nextInt();
        if(num < 0){
            System.out.println("The number is Negative");
        }else{
            System.out.println("The number is Positive");
        }
    }
}

