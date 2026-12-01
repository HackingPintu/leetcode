// class Solution {
//     public int nthUglyNumber(int n, int a, int b, int c) {
//         int smallest = Math.min(a, Math.min(b ,c));
//         int ans = -1;
//         for (int i = smallest; n > 0; i++){
//             if (i % a == 0 || i % b == 0 || i % c == 0){
//                 ans = i;
//                 n--;
//             }
//         }
//         return ans;
//     }
// }
class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long la = a, lb = b, lc = c;
        long ab = lcm(la, lb);
        long ac = lcm(la, lc);
        long bc = lcm(lb, lc);
        long abc = lcm(ab, lc);

        long low = 1;
        long high = 2_000_000_000L;

        while (low < high) {
            long mid = low + (high - low) / 2;
            long count = mid / la + mid / lb + mid / lc
                       - mid / ab - mid / ac - mid / bc
                       + mid / abc;

            if (count >= n) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return (int) low;
    }

    private long gcd(long x, long y) {
        while (y != 0) {
            long temp = x % y;
            x = y;
            y = temp;
        }
        return x;
    }

    private long lcm(long x, long y) {
        if (x == Long.MAX_VALUE || y == Long.MAX_VALUE) {
            return Long.MAX_VALUE;
        }
        long g = gcd(x, y);
        long quotient = x / g;
        if (quotient > Long.MAX_VALUE / y) {
            return Long.MAX_VALUE;
        }
        return quotient * y;
    }
}