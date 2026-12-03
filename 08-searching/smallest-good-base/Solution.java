class Solution {
    public String smallestGoodBase(String n) {
        long num = Long.parseLong(n);

        int maxDigit = 63;

        for(int digits = maxDigit; digits >= 2; digits--){
            long low = 2;
            long high = num-1;

            while(low <= high){
                long mid = low + (high - low)/2;

                long sum=1;
                long power = 1;
                boolean overflow = false;
                for(int i=1; i < digits;i++){
                    if(power > num/mid){
                        overflow = true;
                        break;
                    }

                    power *= mid;
                    if(sum > num - power){
                        overflow = true;
                        break;
                    }

                    sum += power;
                }

                if(overflow || sum > num){
                    high = mid-1;
                }else if(sum < num){
                    low = mid+1;
                }else{
                    return String.valueOf(mid);
                }
            }
        }

        return String.valueOf(num-1);
    }
}