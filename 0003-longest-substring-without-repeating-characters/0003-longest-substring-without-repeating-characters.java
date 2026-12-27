class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int l = 0, r = 0;
        HashMap<Character, Integer> h = new HashMap<>();
        int ans = 0; 

        while(r < n){
            h.put(s.charAt(r), h.getOrDefault(s.charAt(r), 0) + 1);

            while(h.get(s.charAt(r)) > 1){
                h.put(s.charAt(l), h.get(s.charAt(l)) - 1);

                if(h.get(s.charAt(l)) == 0)
                h.remove(s.charAt(l));
                l++;
            }
            ans = Math.max(ans, r - l + 1);
            r++;

        }
        return ans;

    }
}