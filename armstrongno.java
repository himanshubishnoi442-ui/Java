public class armstrongno {
    public static void main(String[] args){
        int a = 153;
        int original = a;
        int sum = 0;
        while(a>0){
            int digit = a%10;
            sum = sum +(digit*digit*digit);
            a = a/10;
        }
        if(sum == original){
            System.out.println(original + "Armstrong number");
        }
        else{
            System.out.println(original + "not armstrong number");
        }
    }
}
