package introduction;

public class Recrev {
    public static void main(String[] args) {
        Rev(1234);
        System.out.println(sum);
    }

    static int sum = 0;

    static void Rev(int n) {
        sum = reverse(n, 0);
    }

    private static int reverse(int n, int result) {
        if (n == 0) {
            return result;
        }
        return reverse(n / 10, result * 10 + n % 10);
    }
}
