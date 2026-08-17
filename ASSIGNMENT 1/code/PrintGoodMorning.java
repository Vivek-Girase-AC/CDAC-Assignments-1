import java.util.Scanner;
public class PrintGoodMorning {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The time: ");
        int num = sc.nextInt();
        if(num >= 5 && num <= 12){
            System.out.println("Good Morning");
        }else{
            System.out.println("Good Afternoon");
        }
    }
}


