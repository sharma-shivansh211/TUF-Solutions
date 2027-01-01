class Solution {
    public int maxProduct(int[] nums) {
        int a = Integer.MIN_VALUE;
        for(int i = 0 ; i < nums.length ; i++){
            int max = Integer.MIN_VALUE;
            int p = 1;
            for(int j = i ; j < nums.length ; j++){
                p *= nums[j];
                max = Math.max(max,p);
            }
            a = Math.max(a,max);
        } 
        return a;
    }
}