class Solution {
    public int pivotIndex(int[] nums) {
        int n=nums.length;
        for(int i=0;i<n;i++){
            int sl=0;
            int sr=0;
            for(int j=0;j<i;j++){
                sl+=nums[j];
            }
            for(int k=i+1;k<n;k++){
                sr+=nums[k];
            }
            if(sl==sr) return i;

        }
        return -1;
        
        }
    }
