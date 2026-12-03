public class Solution {
    /**
     * DO NOT MODIFY THE METHOD NAME OR THE PARAMETERS
     * PLEASE REFER TO THE PROBLEMS.MD FILE FOR QUESTION DETAILS
     **/

    public Solution() {}

    public String everyOtherChar(String str) {
        String newStr = "";
        for (int i = 0; i < str.length(); i += 2){
            if((str.substring(i,i+1)).equals("")){
                i++;}
            newStr += str.substring(i,i+1);
        }
        return newStr;
    }

    public int halvingSteps(int num) {
        int newNum = num;
        int ct = 0;
        while (newNum > 1){
            newNum /= 2;
            ct++;
        }
        return ct;
    }

    public double factorial(int num) {
        double newNum = num;
        if(num == 0){
            newNum = 1;
        } else {
        for (int i = 1; i < num; i++){
            newNum *= i;
        } }
        return newNum;
    }

    public String rightTriangle(int rows, String symbol) {
        String tri = "";
        int length = 0;
        for (int i = 0; i < rows; i++){
            for(int m = length; m >= 0; m--){
            tri += symbol;
            length++;
        }
            tri += "\n";
        }
        return tri;
    }
public static void main(String[] args) {
    Solution s = new Solution();
    System.out.println(s.everyOtherChar("Computer"));   // should print Cmue
    System.out.println(s.everyOtherChar("ab cd"));
    System.out.println(s.halvingSteps(30));             // should print 4
    System.out.println(s.halvingSteps(45));   // returns 5   (45 -> 22 -> 11 -> 5 -> 2 -> 1)
    System.out.println(s.halvingSteps(-3));
    System.out.println(s.factorial(3));   // returns 120.0   (5 * 4 * 3 * 2 * 1)
    System.out.println(s.factorial(0));   // returns 1.0
    System.out.print(s.rightTriangle(3, "*"));          // should print a triangle
}
}
