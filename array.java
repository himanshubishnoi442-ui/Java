public class array {
    public static void main(String[] args){
        int[] nums = {4,5,6,8,7,9};
        int sum = 0;
        for (int n : nums){
            sum+=n;
        }
        System.out.println("Sum: "+sum);
    }
}
