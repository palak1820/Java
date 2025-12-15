import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("welcome");
        int firstNum=input.nextInt();
        System.out.println("please enter your first number: ");
        int secNum=input.nextInt();
        System.out.println("please enter your second number: ");
        int sum=firstNum+secNum;
        System.out.println(sum);
    }
}