// Implement pow(x, n).

public class PowerOfXToTheN {
    public double myPow(double x, int n) {
        if(n == 0) {
            return 1;
        }

        if(n < 0) {
            // -(n + 1) fits in an int even when n is Integer.MIN_VALUE.
            return myPow(1 / x, -(n + 1)) / x;
        }

        return n % 2 == 0 ? myPow(x * x, n / 2) : x * myPow(x * x, n / 2);
    }
}
