class Solution {
    public String replaceDigits(String s) {
        String str="";
        for(int i=0;i<s.length();i++){
            if(!(s.charAt(i)>='a' && s.charAt(i)<='z')) {
                int n=s.charAt(i)-'0';
                str+=(char)(s.charAt(i-1)+n);
            }
            else str+=s.charAt(i);
        }
        return str;
    }
}
