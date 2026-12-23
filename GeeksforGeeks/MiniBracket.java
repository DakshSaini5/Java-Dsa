//Minimum Bracket Reversals to Balance

class Solution {
    public int MiniBracket(String s) {

        if(s.length() % 2 != 0) return -1;

        int openB = 0;
        int closingB = 0;

        for(char ch : s.toCharArray()){

            if(ch == '{'){
                openB++;
            }
            else if(ch == '}'){

                if(openB > 0){
                    openB--;
                }
                else{
                    closingB++;
                }
            }
        }

        return (openB + 1) / 2 + (closingB + 1) / 2;
    }
}