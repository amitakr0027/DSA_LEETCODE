// class Solution {
//     public String minWindow(String s, String t) {
//         int n=s.length();
//         int m=t.length();
//         if(m>n) return "";
//         // if(m==n) return t;
//         int[] freq=new int[26];
//         for(int k=0;k<t.length();k++){
//             freq[s.charAt(k)-'a']++;
//         }

//         String result="";
//         int i=0,j=0;
//         while(j<s.length()) {
            
          

//         }
        
//     }
// }

class Solution {
    public String minWindow(String s, String t) {

        if (t.length() > s.length()) return "";

        int[] freq = new int[128];

        // Store required character frequencies
        for (int i = 0; i < t.length(); i++) {
            freq[t.charAt(i)]++;
        }

        int left = 0;
        int required = t.length();

        int minLen = Integer.MAX_VALUE;
        int start = 0;

        for (int right = 0; right < s.length(); right++) {

            char ch = s.charAt(right);

            if (freq[ch] > 0) {
                required--;
            }

            freq[ch]--;

            // All required characters are present
            while (required == 0) {

                if (right - left + 1 < minLen) {
                    minLen = right - left + 1;
                    start = left;
                }

                char leftChar = s.charAt(left);
                freq[leftChar]++;

                if (freq[leftChar] > 0) {
                    required++;
                }

                left++;
            }
        }

        if (minLen == Integer.MAX_VALUE) return "";

        return s.substring(start, start + minLen);
    }
}