import java.util.Scanner;
import java.util.Stack;

class Main{
    public static int longestValidParentheses(String s){
        
        // 1st way --> without using stack
        
        // Traversing left to right
        // int left = 0;
        // int right = 0;
        // int maxLen = 0;

        // for(int i = 0; i<s.length(); i++){
        //     char ch = s.charAt(i);
        //     if(ch == '('){
        //         left++;
        //     }
        //     else{
        //         right++;
        //     }

        //     if(right == left){
        //         maxLen = Math.max(maxLen, left+right);
        //     }
        //     else if(right > left){
        //         left = 0;
        //         right = 0;
        //     }
        // }

        // // Traversing right to left
        // left = 0;
        // right = 0;

        // for(int i = s.length() - 1; i>=0; i--){
        //     char ch = s.charAt(i);

        //     if(ch == '('){
        //         left++;
        //     }
        //     else{
        //         right++;
        //     }

        //     if(left == right){
        //         maxLen = Math.max(maxLen, left + right);
        //     }
        //     else if(left > right){
        //         left = 0;
        //         right = 0;
        //     }
        // }

        // return maxLen;


        // 2nd way --> using stack
        Stack<Integer> st = new Stack<>();
        st.push(-1);

        int maxLen = 0;

        for(int i = 0; i<s.length(); i++){

            if(s.charAt(i) == '('){
                st.push(i);
            }
            else{
                st.pop();

                if(st.isEmpty()){
                    st.push(i);
                }
                else{
                    maxLen = Math.max(maxLen, i - st.peek());
                }
            }
        }

        return maxLen;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter String: ");
        String s = sc.nextLine();

        int res = longestValidParentheses(s);
        System.out.println(res);
        
    }
}