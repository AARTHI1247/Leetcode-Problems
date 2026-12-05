class Solution {
    public int numberOfAlternatingGroups(int[] colors) {
        int i=0,j=2,count=0;
        while(i<colors.length){
            int inside_count=0; 
            if(i==colors.length-2){
                if((colors[colors.length-2]!=colors[colors.length-1]) &&(colors[colors.length-1]!=colors[0])) count++;
            }
            else if(i==colors.length-1){
                if((colors[colors.length-1]!=colors[0]) &&(colors[0]!=colors[1])) count++;
            }
            else{
            for(int l=i;l<j;l++){
                if(colors[l]!=colors[l+1]){
                    inside_count++;
                }
            }
            }
            if(inside_count==2) count++;
            i++;
            j++;
    }
    return count;
}
}
