class Solution {
    public int[] productExceptSelf(int[] nums) {
        
        int n = nums.length;
        int [] prefx = new int[n];
        int [] suffx = new int[n];

        int [] res = new int[n];

        prefx[0] = 1;
        suffx[n-1] = 1;

        for(int i = 1; i < n;i++){
            prefx[i] = nums[i-1] * prefx[i-1];
        }

        for(int i = n-2; i >= 0;i--){
            suffx[i] = nums[i+1] * suffx[i+1];
        }

        for(int i = 0; i < n;i++){
            res[i] = prefx[i] * suffx[i];
        }

        return res;
    }
}  
