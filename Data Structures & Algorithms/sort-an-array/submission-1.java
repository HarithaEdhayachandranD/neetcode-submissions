class Solution {
    public int[] sortArray(int[] nums) {
        int max=nums[0];
        int min=nums[0];
        for(int i=1;i<nums.length;i++){
            if(nums[i]>max){
                max=nums[i];
            }
            if(nums[i]<min)min=nums[i];
        }
        int[] count=new int[max-min+1];
        for(int i=0;i<nums.length;i++){
            count[nums[i]-min]++;
        }
        for(int i=1;i<count.length;i++){
            count[i]=count[i]+count[i-1];
        }
        int[] b=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            b[--count[nums[i]-min]]=nums[i];
        }
        for(int i=0;i<nums.length;i++){
            nums[i]=b[i];
        }
    
    return nums;
}
}