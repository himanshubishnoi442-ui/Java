
public class PrimeNumbers {

    static boolean isPrime(int n) {

        if (n < 2)
            return false;

        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0)
                return false;
        }

        return true;
    }

    public static void main(String[] args) {

        System.out.print("Primes: ");

        for (int i = 1; i <= 100; i++) {

            if (!isPrime(i))
                continue;

            if (i > 20)
                break;

            System.out.print(i + " ");
        }

        System.out.println();
    }
}
