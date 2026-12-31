class Solution {
    public int missingInteger(int[] nums) {
        int sum=nums[0];
        HashSet<Integer> set=new HashSet<>();
        
        int n=nums.length;
         for(int val:nums){
            set.add(val);
         }
        for(int i=1;i<n;i++){
            if(nums[i]==nums[i-1]+1){
                sum+=nums[i];
            }else{
                break;
            }
        }
        
        while(set.contains(sum)){
           sum++;
        }
        return sum;

    }
}