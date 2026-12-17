import java.util.Scanner;
import java.util.Random;
class randomnumberguess{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        int number = random.nextInt(10)+1;
        System.out.println("Guess the number btw 1 to 10:");
        int guess = sc.nextInt();
        if(guess == number){
            System.out.println("Correct guess");
        }
        else{
            System.out.println("Wrong guess");
            System.out.println("Correct number is: "+ number);
        }
        sc.close();
    }
}