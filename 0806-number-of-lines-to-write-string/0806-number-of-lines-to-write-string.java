class Solution {
    public int[] numberOfLines(int[] widths, String s) {
        int count=1,number=0,index=0;
        for(char c: s.toCharArray()){
          index++;
            if(number+widths[c-'a']==100){
              if(index==s.length()){
                number+=widths[c-'a'];
                break;
              }
                count++;
                number=0;
                continue;
            }
            if(number+widths[c-'a']>100){
                count++;
                number=0;
            }
            number+=widths[c-'a'];

        }
        int[] arr = {count, number};
        return arr;
    }
}