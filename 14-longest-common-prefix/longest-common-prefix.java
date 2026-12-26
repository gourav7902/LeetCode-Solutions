class Solution {
    public String longestCommonPrefix(String[] strs) {
        int n=strs.length;
        String res="";
        Arrays.sort(strs);
        String first=strs[0];
        String second=strs[n-1];
        int size = Math.min(first.length(), second.length());
        for(int i=0;i<size;i++){
            if(first.charAt(i)==second.charAt(i)){
                res+=first.charAt(i);
            }
            else{
                break;
            }
        }
        return res;
    }
}