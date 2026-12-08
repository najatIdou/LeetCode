class Solution {
    public String toGoatLatin(String sentence) {
        String[] words = sentence.split(" ");
        String str="",a="a";
        int index=0;
        for(String word: words){
            index++;
            char c=word.charAt(0);
            if("aeiouAEIOU".indexOf(c) != -1){
                str=str+word+"ma";
            }else{
                str=str+word.substring(1)+word.charAt(0)+"ma";
            }
            str= str + a.repeat(index) + " ";
        }
        return str.trim();
    }
}