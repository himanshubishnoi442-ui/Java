import java.util.Scanner;
class scanner_demo{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter student name:");
        String name = sc.nextLine();
        System.out.println(" name "+ name);
        sc.close();
    }
}