class Solution {
    public int findPermutationDifference(String s, String t) {
        int n1=s.length();
        int n2=t.length();
        int[] arr=new int[26];
        for(int i=0; i<n1; i++){
            arr[s.charAt(i)-'a']=i;
        }
        int ans=0;
        for(int i=0; i<n2; i++){
            ans+=Math.abs(i-arr[t.charAt(i)-'a']);
        }
        return ans;
    }
}