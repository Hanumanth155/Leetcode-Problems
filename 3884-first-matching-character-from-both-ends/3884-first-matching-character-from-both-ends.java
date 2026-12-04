class Solution {
    public int firstMatchingIndex(String s) {
        char[] ch = s.toCharArray();
        int i=0;
        int j=ch.length-1;
        int n=ch.length;
        while(i<=j){
            if(ch[i]==ch[n-i-1]){
                return i;
            }
            i++;
            j--;
        }
        return -1;
    }
}