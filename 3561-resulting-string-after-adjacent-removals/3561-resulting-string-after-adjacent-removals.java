class Solution {
    public String resultingString(String s) {
        char[] ch = s.toCharArray();
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<ch.length;i++){
            int n = sb.length();
            if(n>0 && adjacent(ch[i],sb.charAt(n-1))){
                sb.deleteCharAt(n-1);
            }else{
                sb.append(ch[i]);
            }
        }
        return sb.toString();
    }
    public boolean adjacent(char a,char b){
        return Math.abs(a-b)%24 == 1;
    }
}