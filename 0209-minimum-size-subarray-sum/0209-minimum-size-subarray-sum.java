class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int min = Integer.MAX_VALUE;
        int a = 0;
        int b = a;
        int sum = 0;
        while(a <= b && b < nums.length){
            sum += nums[b];
                while(sum >= target){
                    sum = sum - nums[a];
                    a++;
                    if(min > b - a + 1)
                min = b - a + 1;
                } 
            b++;
        }
        if(b - a == nums.length)
        return 0;
        else
        return min + 1;
    }
    }
