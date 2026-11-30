class Solution {
    public String licenseKeyFormatting(String s, int k) {
        s=s.toUpperCase();
        StringBuilder str= new StringBuilder();
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i)!='-'){
                str.append(s.charAt(i));
            }
        }
        if(str.isEmpty())return "";
        str = new StringBuilder(str).reverse();
        s=""+str.charAt(0);
        for(int i=1; i<str.length(); i++){
          if(i%k==0){
            s+="-";
          }
          s+=str.charAt(i);
        }
        s= new StringBuilder(s).reverse().toString();
        return s;
    }
}