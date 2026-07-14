class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer>hm=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int balance=target-nums[i];
            if(hm.containsKey(balance))return new int[]{hm.get(balance),i};
            else{
                hm.put(nums[i],i);
            }
        }
        return new int[]{};
    }
}
