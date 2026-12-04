class Solution {
    public int vowelStrings(String[] words, int left, int right) {
        String str = "";
        int count = 0;
        for(int i=left; i<=right; i++){
            str = words[i];
            int n = str.length()-1;
            if((str.charAt(0)=='a'|| str.charAt(0)=='e'|| str.charAt(0)=='i'|| str.charAt(0)=='o'|| str.charAt(0)=='u')
            && (str.charAt(n)=='a'|| str.charAt(n)=='e'|| str.charAt(n)=='i'|| str.charAt(n)=='o'|| str.charAt(n)=='u'))
            {
                count++;
            }
        }
        return count;
    }
}