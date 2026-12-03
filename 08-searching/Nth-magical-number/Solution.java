class Solution {
    public int nthMagicalNumber(int n, int a, int b) {
        long lcm = (long)a / gcd(a,b) * b;

        long low = Math.min(a,b);
        long high = (long) n*low;

        long MOD = 1_000_000_007L;

        while(low < high){
            long mid = low + (high - low)/2;

            long count = mid/a + mid/b - mid/lcm;

            if(count < n){
                low = mid+1;
            }else{
                high = mid;
            }
        }

        return (int)(low % MOD);
    }


    private long gcd(long n1, long n2){
        if(n2 == 0){
            return n1;
        }

        return gcd(n2, n1%n2);
    }
}