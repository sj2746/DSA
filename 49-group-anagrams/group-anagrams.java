class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> anagram=new HashMap<>();
        for(String word:strs){
            char[] sortedChar=word.toCharArray();
            Arrays.sort(sortedChar);
            String wor=new String(sortedChar);
            if(anagram.containsKey(wor)){
                anagram.get(wor).add(word);
            }else{
                List<String> empt=new ArrayList<>();
                empt.add(word);
                anagram.put(wor,empt);
            }

        }
        return new ArrayList<>(anagram.values());
    }
}