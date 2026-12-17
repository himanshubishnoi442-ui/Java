import java.util.Scanner;
class portfolio{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("=================================");
        System.out.println("         MY PORTFOLIO            ");
        System.out.println("=================================");

        System.out.println("Enter your name: ");
        String name = sc.nextLine();

        System.out.println("Enter your age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter your course: ");
        String course = sc.nextLine();

        System.out.println("Enter your college name: ");
        String college = sc.nextLine();
        
        System.out.println("Enter your hobbies: ");
        String hobbies = sc.nextLine();

        System.out.println("Enter your skills: ");
        String skills = sc.nextLine();

        System.out.println("===================================");
        System.out.println("            MY PORTFOLIO           ");
        System.out.println("===================================");


        System.out.println("name: "+name);
        System.out.println("age: "+age);
        System.out.println("course: "+course);
        System.out.println("college: "+college);
        System.out.println("hobbies: "+hobbies);
        System.out.println("skills: "+skills);

        System.out.println("===================================");
        System.out.println("            THANK YOU              ");
        System.out.println("===================================");
        sc.close();
        }
}




