class Solution {
    public String shortestPalindrome(String s) {
        // StringBuilder r = new StringBuilder();
        // String o="";
        // for(int i=0;i<s.length();i++){
        //     r.append(s.charAt(i));
        //     o=r.toString();

        // }
        // for(int i=1;i<s.length();i++){
        //   if(isPalindrome(o)==true) return o;

        //   r.insert(0, s.charAt(i));
           
        //     o=r.toString();

        // }
        //   return o;

    //     int n=s.length();
    //     int len=n;
    //     while(len>0){
    //         String prefix= s.substring(0,len);
    //         if(isPalindrome(prefix)==true){
    //             break;
    //         }
    //         len--; 
    //     }
    //     String suffix=s.substring(len);
    //     return new StringBuilder(suffix).reverse().toString()+s;
        
    // }
    // public boolean isPalindrome(String s){
    //     int left=0;
    //     int right=s.length()-1;
    //     while(left<right){
    //         if(s.charAt(left)!=s.charAt(right)){
    //             return false;
    //         }
    //         left++;
    //         right--;
            
    //     }
    //     return true;

      String rev = new StringBuilder(s).reverse().toString();

        String str = s + "#" + rev;

        int[] lps = new int[str.length()];

        int i = 1;
        int len = 0;

        while (i < str.length()) {

            if (str.charAt(i) == str.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } 
            else {
                if (len != 0) {
                    len = lps[len - 1];
                } 
                else {
                    lps[i] = 0;
                    i++;
                }
            }
        }

        int prefixLength = lps[str.length() - 1];

        String suffix = s.substring(prefixLength);

        return new StringBuilder(suffix).reverse().toString() + s;
    }
}