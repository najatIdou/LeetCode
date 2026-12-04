class Solution {
    public boolean judgeCircle(String moves) {
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0; i<moves.length(); i++){
            map.put(moves.charAt(i),map.getOrDefault(moves.charAt(i),0)+1);
        }
        int u=map.getOrDefault('U',0);
        int d=map.getOrDefault('D',0);
        int l=map.getOrDefault('L',0);
        int r=map.getOrDefault('R',0);
        return u==d && r==l;
    }
}