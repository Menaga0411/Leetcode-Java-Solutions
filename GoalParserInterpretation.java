class Solution {
    public String interpret(String command) {
     String result="";
     for(int i=0;i<command.length();i++){
     if(command.charAt(i)=='G'){
        result=result+"G";
     }
     else if(command.substring(i,i+2).equals("()")) {
     result=result+"o";
     i++;
     }
     else if(command.substring(i,i+4).equals("(al)")) {
        result=result+"al";
        i=i+3;
     }
     }  
     return result;
    }
}
