class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int count1=0;
        int count2=0;
        int num1 = Integer.MIN_VALUE;
        int num2 = Integer.MIN_VALUE;
        List<Integer> ans = new ArrayList<>();
        for(int i=0; i<nums.length; i++){
            if(count1==0 && num2 != nums[i]){
                num1= nums[i];
                count1++;
            }
            else if(count2==0 && num1 != nums[i]){
                num2= nums[i];
                count2++;
            }
            else if(nums[i]==num1){
                count1++;
            }
            else if(nums[i]==num2){
                count2++;
            }
            else{
                count1--;
                count2--;
            }
        }
        count1=0;
        count2=0;
        for(int n:nums){
            if(n==num1) count1++;
            if(n==num2) count2++;
        }
        if(count1>nums.length/3){
            ans.add(num1);
        }
        if(count2>nums.length/3){
            ans.add(num2);
        }
        return ans;
    }
}