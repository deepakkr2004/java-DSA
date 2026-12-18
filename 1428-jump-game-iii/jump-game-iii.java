class Solution {
    public boolean canReach(int[] arr, int start) {
        return dfs(arr, start);
    }
    public boolean dfs(int arr[], int i){
        if(i<0 || i>=arr.length || arr[i]<0){
            return false;
        }
        if(arr[i] == 0){
            return true;
        }
        arr[i] = -arr[i];
        boolean left = dfs(arr, i-arr[i]);
        boolean right = dfs(arr, i+arr[i]);
        return left || right;
    }
}