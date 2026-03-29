class Solution {
    long gcd(long a, long b) {
        while (b > 0) {
            long temp = a;
            a = b;
            b = temp % b;
        }
        return a;
    }

    public int nthMagicalNumber(int n, int a, int b) {
        long mod = (long) (Math.pow(10, 9) + 7);
        long low = Math.min(a, b), high = (long) n * Math.min(a, b);
        long lcm = (a * b) / gcd(a, b);
        while (low < high) {
            long mid = low + (high - low) / 2;
            if (((mid / a) + (mid / b) - (mid / lcm)) < n)
                low = mid + 1;
            else
                high = mid;
        }
        return (int) (low % mod);
    }
}