package moglix.test;

import java.util.Scanner;
import java.util.Stack;

public class MoglixTest
{
    public static int longestValidParentheses(String s)
    {
        Stack<Integer> stack = new Stack<>();
        stack.push(-1);

        int maxLength = 0;

        for (int i = 0; i < s.length(); i++)
        {
            if (s.charAt(i) == '(')
                stack.push(i);
            else
            {
                stack.pop();

                if (stack.isEmpty())
                    stack.push(i);
                else
                    maxLength = Math.max(maxLength, i - stack.peek());
            }
        }

        return maxLength;
    }

    public static void main(String[] args)
    {
    	Scanner sc = new Scanner(System.in);
    	
    	System.out.println("Enter input:");
        String s = sc.nextLine();

        System.out.println("Length = "+longestValidParentheses(s));
    }
}
