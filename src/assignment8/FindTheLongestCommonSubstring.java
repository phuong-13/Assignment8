package assignment8;

public class FindTheLongestCommonSubstring {

    public static String longestCommonSubstring(String s1, String s2) {

        String shorter = s1.length() <= s2.length() ? s1 : s2;
        String longer = s1.length() > s2.length() ? s1 : s2;

        String longestSubstring = "";

        for (int start = 0; start < shorter.length(); start++) {
            for (int end = start + 1; end <= shorter.length(); end++) {
                String substring = shorter.substring(start, end);

                if (longer.contains(substring) && substring.length() > longestSubstring.length()) {
                    longestSubstring = substring;
                }
            }
        }

        return longestSubstring;
    }

    public static void main(String[] args) {
        String s1 = "ABCDEF";
        String s2 = "XBCYDEFZ";

        System.out.println("Longest common substring: " + longestCommonSubstring(s1, s2));
    }
}

