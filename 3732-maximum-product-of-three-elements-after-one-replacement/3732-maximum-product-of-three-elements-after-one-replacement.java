class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);

        int negCount = 0, i = 0, j = nums.length - 1;
        int max1 = Math.abs(nums[i]), max2 = Math.abs(nums[j]), thirdi = -1;
        
        if (i + 1 == j - 1) {
            if ((max1 > max2) && (max2 < Math.abs(nums[i + 1])))
                max2 = Math.abs(nums[i + 1]);
            
            else if ((max2 > max1) && (max1 < Math.abs(nums[i + 1])))
                max1  = Math.abs(nums[i + 1]);
        }
        
        else {
            if (Math.abs(nums[i + 1]) > Math.abs(nums[j - 1])) {
                thirdi = i + 1;
                int num = Math.abs(nums[thirdi]);
    
                if (num > max2)
                    max2 = num;
            }
            
            else {
                thirdi = j - 1;
                int num = Math.abs(nums[thirdi]);
    
                if (num > max1)
                    max1 = num;
            }
        }

        return (long) max1 * max2 * 100000;
    }
}