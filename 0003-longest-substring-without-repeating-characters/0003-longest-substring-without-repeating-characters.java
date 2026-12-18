class Solution {
    public int lengthOfLongestSubstring(String s) {

        HashSet <Character> set = new HashSet<>();

        int max = 0;
        int start_idx = 0;

        for(int i = 0; i < s.length(); i++){

            while(set.contains(s.charAt(i))){

                set.remove(s.charAt(start_idx));
                start_idx ++;

            }

            set.add(s.charAt(i));

            max = Math.max(max , i - start_idx + 1);
            // use left right instead i and start_idx
        }

            return max;

    }
}