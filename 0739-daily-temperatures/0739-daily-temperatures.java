class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Deque <Integer> temp = new ArrayDeque<>();
        int n = temperatures.length;
        int [] ans = new int[n];

        for(int i = 0; i < temperatures.length; i++){
            while(!temp.isEmpty() && temperatures[i] > temperatures[temp.peek()]){
                int previous = temp.pop();
                ans[previous] = i - previous;
            }
            temp.push(i);
        }
        return ans;
    }
}
        //Brute Force Approach
        // if(temperatures.length == 0) return new int[0];

        // int n = temperatures.length;
        // int [] warmerDays = new int[n];

        // for(int i = 0; i < temperatures.length; i++){
        //     for(int j = i+1; j < temperatures.length; j++){
        //         if(temperatures[j] > temperatures[i]){
        //             int days = j - i;
        //             warmerDays[i] = days;
        //             break;
        //         }
        //     }
        // }
        // return warmerDays;
