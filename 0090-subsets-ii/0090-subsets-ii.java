class Solution {
    public void recursion(int[] arr,int idx,List<Integer> temp,List<List<Integer>> ans){
        
            ans.add(new ArrayList<>(temp));
          
        for(int i=idx; i<arr.length; i++){
            
            if(i>idx && arr[i]==arr[i-1]) continue;
            temp.add(arr[i]);
            recursion(arr,i+1,temp,ans);
            temp.remove(temp.size()-1);
            // recursion(arr,i+1,temp,ans);
        }
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> temp=new ArrayList<>();
        recursion(nums,0,temp,ans);
        return ans;
    }
}