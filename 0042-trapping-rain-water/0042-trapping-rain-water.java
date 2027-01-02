class Solution {
    public int trap(int[] arr) {
        int n=arr.length;
        if(n<3) return 0;
        int leftmax[]=new int[n];
        int rightmax[]=new int[n];
        leftmax[0]=arr[0];
        rightmax[n-1]=arr[n-1];
        for(int i=1;i<n;i++){
              leftmax[i]=Math.max(leftmax[i-1],arr[i]);
        }
        for(int i=n-2;i>=0;i--){
            rightmax[i]=Math.max(rightmax[i+1],arr[i]);
        }
        int ans=0;
        for(int i=1;i<n-1;i++){
            ans+=(Math.min(leftmax[i],rightmax[i])-arr[i]);
        }
        return ans;
    }
}