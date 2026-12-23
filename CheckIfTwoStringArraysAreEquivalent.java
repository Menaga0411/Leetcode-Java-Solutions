class Solution {
    public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
      String S1="";
      String S2="";
      for(int i=0;i<word1.length;i++){
        S1=S1+word1[i];}
      for(int i=0;i<word2.length;i++){   
        S2=S2+word2[i];
      }
     if(S1.equals(S2)){
        return true;
     }
     else{
        return false;
     }
    }
}
