public class greatestamongthree {
    public static void main(String[] args){
        int a = 12;
        int b = 10;
        int c = 15;
        if(a>=b && a>=c){
            System.out.println("greatest no. is a:"+a);
        }
        else if(b>=a && b>=c){
            System.out.println("greatest no. is b:"+b);
        }
        else{
            System.out.println("greatest no. is c:"+c);
        }
        }
    }