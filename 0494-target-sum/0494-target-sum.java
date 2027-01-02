class Solution {
    public int recursion(int[] arr,int i,int sum,int trg){
         if(arr.length==i) {
            if(sum==trg) return 1;
            return 0;
        }
        int pos=recursion(arr,i+1,sum+arr[i],trg);
        int neg=recursion(arr,i+1,sum-arr[i],trg);
        return pos+neg;
    }
    public int findTargetSumWays(int[] nums, int target) {
        
         return recursion(nums,0,0,target);
    }
}