class Solution {
    public boolean halvesAreAlike(String s) {
     int mid=s.length()/2;
     int count1=0;
     int count2=0;
     for(int i=0;i<mid;i++){
        if( Character.toLowerCase(s.charAt(i))=='a'||
            Character.toLowerCase( s.charAt(i))=='e'||
             Character.toLowerCase(s.charAt(i))=='i'||
            Character.toLowerCase( s.charAt(i))=='o'||
             Character.toLowerCase(s.charAt(i))=='u'){
                count1++;
            } }
             for(int i=mid;i<s.length();i++){
        if(  Character.toLowerCase(s.charAt(i))=='a'||
             Character.toLowerCase(s.charAt(i))=='e'||
             Character.toLowerCase(s.charAt(i))=='i'||
             Character.toLowerCase(s.charAt(i))=='o'||
             Character.toLowerCase(s.charAt(i))=='u'){
                count2++;   
    }}
    if(count1 == count2){
        return true;
    }
    else {
        return false;
    }
}
}
