class Solution {
    public List<List<Integer>> largeGroupPositions(String s) {
        int count=1, start=0,end=0;
        HashMap<int[], Integer> map = new HashMap<>();
        for(int i=1; i<s.length(); i++){
            if(s.charAt(i)==s.charAt(i-1)){
                count++;
            }else{
                end=i-1;
                start=i-count;
                if(count>=3){
                    map.put(new int[]{start, end},count);
                }
                count=1;
            }
        }
        if(count>=3){
            end=s.length()-1;
            start=s.length()-count;
            map.put(new int[]{start,end},count);
        }
        List<List<Integer>> list = new ArrayList<>();
        for (int[] key : map.keySet()) {
            list.add(Arrays.stream(key).boxed().collect(Collectors.toList()));
        }
        list.sort(Comparator.comparingInt(a -> a.get(0)));
        return list;
    }
}