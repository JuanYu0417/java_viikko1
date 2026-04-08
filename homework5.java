import java.util.Scanner;

public class homework5 {
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a temperature number: ");
    double number = sc.nextDouble();
    if(number<0){
        System.out.println("Pue talvitakki");
    }else if(number>=0&& number<20){
         System.out.println("Kevyt takki riittää");
    }else{
        System.out.println("T-paitakeli");
    }
    sc.close();
    }
}
