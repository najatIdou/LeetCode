class Solution {
    public int findComplement(int num) {
        String binary = Integer.toBinaryString(num), n="";
        for(int i=0; i<binary.length(); i++){
            if(binary.charAt(i)=='1'){
                n+="0";
            }else{
                n+="1";
            }
        }
        return Integer.parseInt(n, 2);
    }
}