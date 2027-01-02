class Solution {
    public int secondHighest(String s) {
        int largest = -1;
        int secondlargest = -1 ;
         
        for(int i=0; i < s.length(); i++){
         if (s.charAt(i) >= '0' && s.charAt(i) <= '9') {

         int current = s.charAt(i) - '0';

          if(current > largest){
            
            secondlargest = largest;
            largest = current;
          }else if(current < largest && current > secondlargest){
           secondlargest = current;
          }
         }
        }
        return secondlargest;
        

    }
}