package Stacks_Queues;

import java.util.Scanner;

public class practice2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String expr = sc.nextLine();

        Stack stack = new ArrayStack(expr.length());

        for (int i = 0; i < expr.length(); i++) {
            stack.push(expr.charAt(i));
        }
        StringBuffer sb = new StringBuffer();
        while (!stack.isEmpty()) {
            char ch = stack.pop();
            if (ch == '(') sb.append(')');
            else if (ch == ')') sb.append('(');
            else sb.append(ch);
        }
        System.out.println(sb);
    }

}