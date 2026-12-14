class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> no=new HashSet<>();
        for(int i:nums){
            no.add(i);
        }
        if(nums.length==no.size()){
            return false;
        }else{
            return true;
        }
    }
}