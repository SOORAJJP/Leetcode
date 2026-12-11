class Solution {
    public int countElements(int[] nums) {
        Arrays.sort(nums);
        int min=nums[0];
        int max=nums[nums.length-1];
        int c=0;
        for(int x:nums){
            if(x>min && x<max){
                c++;
            }
        }
        return c;
    }
}