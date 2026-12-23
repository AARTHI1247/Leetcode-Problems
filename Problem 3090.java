class Solution {
    public boolean istrue( HashMap<Character,Integer> map){
        for(int num:map.values()){
            if(num>2) return false;
        }
            return true;
    }
    public int maximumLengthSubstring(String s) {
        int i=0,j=0,max=0;
        HashMap<Character,Integer> map=new HashMap<>();
        for(int l=0;l<s.length();l++) map.put(s.charAt(l),0);
        while(j<s.length()){
            int num=map.get(s.charAt(j))+1;
            map.put(s.charAt(j),num);
            while(istrue(map)!=true){
            int val=map.get(s.charAt(i))-1;
            map.put(s.charAt(i),val);
            i++;}
            max=Math.max(max,j-i+1);
            j++;
        }
        return max;
    }
}
