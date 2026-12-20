class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;

        long result = 0;

        for(int i = 0;i<n-1;i++){
            int mn = nums[i];
            int mx = nums[i];

            for(int j = i+1;j<n;j++){
                mn = Math.min(mn,nums[j]);
                mx = Math.max(mx,nums[j]);

                result += mx - mn;
            }
        }

        return result;
    }
}