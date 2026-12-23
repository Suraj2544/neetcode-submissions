class Solution {
    public String minWindow(String s, String t) {
        if(s.length() < t.length()){
            return "";
        }
        int[] tMap =new int[128];
        int[] sMap =new int[128];

        for(char ch:t.toCharArray()){
            tMap[ch]++;
        }
        int left=0;
        int minLength=Integer.MAX_VALUE;
        int minStart=0;
        for(int right=0;right<s.length();right++){
            char rightch=s.charAt(right);
            sMap[rightch]++;

            while(isEqual(tMap,sMap)){
                if(right-left+1 < minLength){
                    minLength=right-left+1;
                    minStart=left;
                }

                char leftch=s.charAt(left);
                sMap[leftch]--;
                left++;
            }

        }
        return minLength==Integer.MAX_VALUE ? "" : s.substring(minStart,minStart+minLength);

    }

    private boolean isEqual(int[] tMap,int[] sMap){
        for(int i=0;i<128;i++){
            if(tMap[i] > sMap[i]){
                return false;
            }
        }
        return true;
    }
}
