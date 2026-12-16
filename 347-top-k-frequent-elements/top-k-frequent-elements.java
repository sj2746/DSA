class Solution {
    public int[] topKFrequent(int[] nums, int k) {
      HashMap<Integer,Integer> map=new HashMap<>();
      for(int num:nums){
        map.put(num,map.getOrDefault(num,0)+1);
      }
      List<Integer>[] list=new List[nums.length+1];
      for(int i=0;i<list.length;i++){
        list[i]=new ArrayList();
      }
      for(Map.Entry<Integer,Integer> entry:map.entrySet()){
        int index=entry.getValue();
        int val=entry.getKey();
        list[index].add(val);
      }
      int count=0;
      int[] ans=new int[k];
      for(int i=list.length-1;i>=0;i--){
        for(int a:list[i]){
            if(count==k){
                return ans;
            }
            ans[count]=a;
            count++;
        }
      }  
      return ans;
    }
}