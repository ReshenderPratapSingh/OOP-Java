package farzi;
public class GoodNumbers {
    public static void main(String[] args) {
        new GoodNumbers().test();
    }
    public void test() {
        GoodNumbers sol = new GoodNumbers();
        System.out.println(sol.countGoodNumbers(1)); // Your test input
    }
    public int countGoodNumbers(long n) {
        int mod = 1000000007;
        long evenPositions = (n + 1) / 2;
        long oddPositions = n / 2;

        long countEvenWays = power(5, evenPositions, mod);
        long countOddWays = power(4, oddPositions, mod);
        long result = (countEvenWays * countOddWays) % mod;

        return (int) result;
    }
    long power(int base, long exponent, int mod) {
        if(exponent == 0) {
            return 0;
        }
        if(exponent == 1) {
            return base;
        }
        long result = base * power(base, exponent - 1, mod) % mod;
        return result;
    }
}
