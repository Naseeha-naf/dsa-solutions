class Solution {
    public int lengthOfLongestSubstring(String s) {
        String r="";
        int count=0;
        int maxCount=0;
        for(int i=0;i<s.length();i++){
            while(r.contains((String.valueOf(s.charAt(i))))){
                r=r.substring(1);
                count--; 
            }
            r+=s.charAt(i);
            count++;
            maxCount=Math.max(count,maxCount);
            }
         return maxCount;
        }
    }
