class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        findComb(0, candidates, target, new ArrayList<>(), ans);
        return ans;
    }
    private void findComb(int index, int[] arr, int target, List<Integer> temp, List<List<Integer>> ans){
        if(target == 0){
            ans.add(new ArrayList<>(temp));
            return;
        }
        if(index == arr.length){
            return;
        }
        if(arr[index] <= target){
            temp.add(arr[index]);

            findComb(index, arr, target-arr[index], temp, ans);
            //backtrack
            temp.remove(temp.size()-1);
        }
        findComb(index+1, arr, target, temp, ans);
    }
}