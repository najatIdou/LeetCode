class Solution {
    public boolean checkRecord(String s) {
        int count=0;
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i)=='A')count++;
            if(count>=2) return false;
            if(s.charAt(i)=='L'){
                int c=1, index=i+1;
                while(index<s.length() && index<=i+2){
                    if(s.charAt(index)=='L')c++; index++;
                    if(c>2) return false;
                }
            }
        }
        return true;
    }
}