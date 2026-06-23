class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> answers = new ArrayList<>();
        List<String> empty = new ArrayList<>();
        HashMap<String, List<String>> map = new HashMap();
        for(int i = 0; i<strs.length; i++){
            char[] chars = strs[i].toCharArray();
            Arrays.sort(chars);
            String sorted = new String(chars);
            if(!map.containsKey(sorted)){
                List<String> list = new ArrayList<>();
                list.add(strs[i]);
                map.put(sorted, list);
            }else{
                List<String> temp = map.get(sorted);
                temp.add(strs[i]);
            }
        }
        for(String key: map.keySet()){
            answers.add(map.get(key));
        }
        return answers;
    }
}
