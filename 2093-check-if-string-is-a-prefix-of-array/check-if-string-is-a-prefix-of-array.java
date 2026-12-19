class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int left = 0;
        String concat = "";

        for(int right = 0; right < words.length; right++) {
            String word = words[right];

            if(left + word.length() > s.length()) {
                return false;
            }

            if(!s.substring(left).startsWith(word)) {
                return false;
            }

            concat += word;
            left += word.length();

            if(s.equals(concat)) {
                return true;
            }
        }

        return s.equals(concat);
    }
}