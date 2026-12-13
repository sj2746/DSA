class Solution {
    public int[] twoSum(int[] nums, int target) {
       HashMap<Integer,Integer> map=new HashMap<>();
       for(int i=0;i<nums.length;i++){
        int inv=target-nums[i];
        if(map.containsKey(inv)){
            return new int[]{map.get(inv),i};
        }else{
            map.put(nums[i],i);
        }
       }
       return new int[]{};
    }
}