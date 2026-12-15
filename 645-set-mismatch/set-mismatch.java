class Solution {
    public int[] findErrorNums(int[] nums) {
        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<n; i++){
            map.put(nums[i], map.getOrDefault(nums[i], 0)+1);
        }
        int missing = 0;
        int dublicate = 0;
        for(int i=1; i<=n; i++){
            if(map.containsKey(i)){
                if(map.get(i) == 2){
                    dublicate = i;
                }
            }else{
                missing = i;
            }
        }
        return new int[]{dublicate, missing};
    }
}