package farzi;

public class RemoveConsecutiveDuplicates {
    static class Solution {
        public static void main(String[] args) {
            // code here
            String s = "aabaa";
            if(s.length() == 1) return;
            System.out.println(findDuplicates(s, 0, 1));
        }
        static String findDuplicates(String s, int i, int j) {
            if(i == s.length()) {
                return s;
            }
            if(j == s.length()) {
                return s;
            }
            if(s.charAt(i) == s.charAt(j)) {
                return findDuplicates(removeDuplicates(s, j), i, i + 1);
            }
            return findDuplicates(s, i + 1, i + 1);
        }
        static String removeDuplicates(String s, int j) {
            StringBuilder sb = new StringBuilder();
            for(int i=0; i<s.length(); i++) {
                if(i != j) sb.append(s.charAt(i));
            }
            System.out.println(sb);
            return sb.toString();
        }
    }
}
