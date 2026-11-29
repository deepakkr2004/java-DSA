class Solution {
    public int reductionOperations(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        int operation = 0;
        for(int i=n-1; i>=1; i--){
            if(nums[i] == nums[i-1]){
                continue;
            }
            operation += (n-i);
        }
        return operation;
    }
}