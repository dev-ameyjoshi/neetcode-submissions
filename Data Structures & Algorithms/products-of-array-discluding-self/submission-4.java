class Solution {
    public int[] productExceptSelf(int[] nums) {

        int prod = 1, zeroCount = 0;
        int n = nums.length;

        //Prefix Product : ,else zeroCount++

        for(int i = 0; i <n; i++){
            if(nums[i] != 0){
                prod *= nums[i];
            }else{
                zeroCount++;
            }
        }


        //Base case : 

        if(zeroCount > 1){
            return new int[n];
        }

        // To iterate and store the calculated division if zero Count < 0 in res array else rest of the elements in the array end up being 0.
        int res[] = new int[n];

        for(int i = 0; i < n;i++){
            if(zeroCount > 0){
                res[i] = (nums[i] == 0) ? prod : 0;
            }else{
                res[i] = prod/nums[i];
            }
        }

        return res;

    }
}  
