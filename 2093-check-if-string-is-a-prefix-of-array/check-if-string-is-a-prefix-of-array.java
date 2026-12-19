class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i = 0;
        int limit = s.length();
        for (String word : words){
            int len = word.length();
            char ch = word.charAt(0);
            if (ch != s.charAt(i)) return false;
            i += len;
            if (i >= limit) break;
        }
        if (i != limit) return false;
        return true;
    }
}