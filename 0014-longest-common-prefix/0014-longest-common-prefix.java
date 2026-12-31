class Solution {
    public String longestCommonPrefix(String[] s) {
        int k=0;
        String ans="";
        boolean t=true;
        int n=s.length;
        while(t){
            if(k>=s[0].length()) break;
            char ch=s[0].charAt(k);
            for(int i=1;i<n;i++){
                if(k>=s[i].length()|| ch!=s[i].charAt(k)){
                    t=false;
                    break;
                }
            }
            if(t){

                ans+=ch;
                k++;
            } 
        }
        return ans;
    }
}