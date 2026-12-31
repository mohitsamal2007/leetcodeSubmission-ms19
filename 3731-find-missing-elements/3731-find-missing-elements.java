class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        Arrays.sort(nums);
        int i=nums[0];
        int j=nums[nums.length-1];
        List<Integer> al=new ArrayList<Integer>();
        for(int k=i;k<=j;k++){
            al.add(k);
        }
        for(int f=0;f<nums.length;f++){
           if(al.contains(nums[f])){
            al.remove(Integer.valueOf(nums[f]));
           }
        }
        return al;

    }
}