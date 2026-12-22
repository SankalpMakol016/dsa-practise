class Solution {
    public int[] searchRange(int[] nums, int target) {
        int first = lowerBound(nums, target);
        int last = UpperBound(nums, target)-1;
        int n = nums.length;
        if(first!=n && last!=n && nums[first]==target && nums[last]==target){
            return new int[]{first,last};
        }else{
            return new int[]{-1,-1};
        }
    }
    public int lowerBound(int[]nums,int target){
        int low=0;
        int high = nums.length-1;
        while(low<=high){
            int mid = low + (high-low)/2;
            if(nums[mid]>= target){
                high = mid-1;
            }else{
                low = mid+1;
            }
        }
        return low;
    }
    public int UpperBound(int[]nums,int target){
        int low=0;
        int high = nums.length-1;
        while(low<=high){
            int mid = low + (high-low)/2;
            if(nums[mid]> target){
                high = mid-1;
            }else{
                low = mid+1;
            }
        }
        return low;
    }
}