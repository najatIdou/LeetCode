class Solution {
    public int countPrimeSetBits(int left, int right) {
        int count=0;
        for (int i=left; i<=right; i++){
            String binary = Integer.toBinaryString(i);
            int number=0;
            for(int j=0; j<binary.length(); j++){
                number+=binary.charAt(j)&1;
            }
            if (number==2 || number==3 || number==5 || number==7 || number==11 || number==13 || number==17 || number==19) count++;
        }
        return count;
    }
}