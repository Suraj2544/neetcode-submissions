class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n=s.length();
        if(n==0){
            return 0;
        }
        else if(n==1){
            return 1;
        }
        int max=0;
        int left=0;
        HashSet <Character> set=new HashSet <>();
        for(int right=0;right<n;right++){
            while(set.contains(s.charAt(right))){
                set.remove(s.charAt(left));
                left++;
            }

            set.add(s.charAt(right));
            max=Math.max(max,set.size());
        }
        return max;
    }
}
