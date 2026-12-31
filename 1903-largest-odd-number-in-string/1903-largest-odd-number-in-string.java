class Solution {
    public String largestOddNumber(String num) {
        StringBuilder sb=new StringBuilder();
        int n=num.length();
        boolean flag=false;
        while(n>0){
            char ch=num.charAt(n-1);
            if((ch-'0')%2!=0){
                flag=true;
                break;
            }
            n--;
        }
        if(flag){
            while(n>0){
                sb.append(num.charAt(n-1));
                n--;
            }
        }else{
            return "";
        }
        return sb.reverse().toString();
    }
}