import java.util.*;

class Solution {
    public int largestAltitude(int[] gain) {
        int max = 0;
        List<Integer> godo = new ArrayList<>();
        int temp = 0;

        for(int i = 0; i < gain.length; i++){
            temp += gain[i];
            godo.add(temp);    
        }

        for(var g : godo){
            max = Math.max(g, max);
        }
        return max;
    }
}