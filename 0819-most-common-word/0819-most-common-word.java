class Solution {
    public String mostCommonWord(String paragraph, String[] banned) {
        HashMap<String, Integer> map= new HashMap<>();
        String[] words = paragraph.toLowerCase().replaceAll("[^a-zA-Z0-9\\s]", " ").split("\\s+");
        for(String word: words){
            if(Arrays.asList(banned).contains(word))continue;
            map.put(word,map.getOrDefault(word,0)+1);
        }
        String maxKey = null;
        int maxValue = Integer.MIN_VALUE;
        
        for (String key : map.keySet()) {
            if (map.get(key) > maxValue) {
                maxValue = map.get(key);
                maxKey = key;
            }
        }
        return maxKey;
    }
}