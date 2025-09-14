import java.util.HashMap;
import java.util.Map;
class Solution {
    public boolean wordPattern(String pattern, String s) {
        String[] words = s.split(" ");
        if (words.length != pattern.length()) return false;
        Map<Character, String> charToWord = new HashMap<>();
        Map<String, Character> wordToChar = new HashMap<>();
        for (int i = 0; i < pattern.length(); i++) {
            char p = pattern.charAt(i);
            String w = words[i];
            if (charToWord.containsKey(p) && !charToWord.get(p).equals(w)) return false;
            if (wordToChar.containsKey(w) && wordToChar.get(w) != p) return false;
            charToWord.put(p, w);
            wordToChar.put(w, p);
        }
        return true;
    }
}