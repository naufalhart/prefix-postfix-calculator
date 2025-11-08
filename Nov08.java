import java.util.Scanner;

class Node {
    char value;
    Node prev;

    Node(char value) {
        this.value = value;
    }
}

class Stack {
    Node top;
    int length = 0;

    Stack() {};

    public boolean isEmpty() {
        if (this.length == 0) {
            return true;
        }
        return false;
    }

    public void push(char value) {
        Node new_node = new Node(value);

        if (this.isEmpty()) {
            this.top = new_node;
            this.length++;
        }
        else {
            new_node.prev = this.top;
            this.top = new_node;
            this.length++;
        }
    }

    public Node pop() {
        if (this.isEmpty()) {
            return null;
        }
        else {
            Node current = this.top;
            this.top = this.top.prev;
            current.prev = null;
            this.length--;
            return current;
        }
    }

    public Node peek() {
        if (this.isEmpty()) {
            return null;
        }
        return this.top;
    }
}

public class Nov08 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Convert to postfix or prefix: ");
        String operation = scan.nextLine();

        System.out.print("Input expression: ");
        String expression = scan.nextLine();
        
        if (Nov08.containsBracket(expression) && !Nov08.isBracketSymmetric(expression)) {
            System.out.println("Expression is invalid (Bracket is not symmetric)");
            return;
        }

        String output = "";
        if (operation.equalsIgnoreCase("POSTFIX")) {
            output = Nov08.infixToPostfix(expression);
            System.out.println("Postfix: " + output);
        }
        else if (operation.equalsIgnoreCase("PREFIX")) {
            output = Nov08.infixToPrefix(expression);
            System.out.println("Prefix" + output);
        }
        else {
            System.out.println("Invalid operation!");
        }

        scan.close();
    }

    public static boolean containsBracket(String expression) {
        boolean result = false;
        for (int i = 0; i < expression.length(); i++) {
            if (expression.charAt(i) == '(' ||expression.charAt(i) == '{' ||expression.charAt(i) == '[') {
                result = true;
                break;
            }
        }
        return result;
    }

    public static boolean isBracketSymmetric(String expression) {
        boolean result = false;
        Stack stack = new Stack();
        for (int i = 0; i < expression.length(); i++) {
            char token = expression.charAt(i);

            if (Nov08.tokenOpenChecker(token)) {
                stack.push(token);
            }
            else if (Nov08.tokenCloseChecker(token)) {
                char openToken;
                try {
                    openToken = stack.pop().value;
                } catch (Exception e) {
                    result = false;
                    break;
                }

                if (Nov08.tokenPairChecker(openToken, token)) {
                    result = true;
                }
                else {
                    result = false;
                    break;
                }
            }
        }
        if (stack.length != 0) {
            result = false;
        }
        return result;
    }

    public static boolean tokenOpenChecker(char value) {
        if (value == '(' ||
                value == '{' ||
                value == '[') {
            
            return true;
        }
        return false;
    }

    public static boolean tokenCloseChecker(char value) {
        if (value == ')' ||
                value == '}' ||
                value == ']') {
            
            return true;
        }
        return false;
    }

    public static boolean tokenPairChecker(char open, char close) {
        if (open == '(' && close == ')') {
            return true;
        }
        else if (open == '{' && close == '}') {
            return true;
        }
        else if (open == '[' && close == ']') {
            return true;
        }
        return false;
    }

    public static String infixToPostfix(String expression) {
        Stack stack = new Stack();
        String output = "";
        for (int i = 0; i < expression.length(); i++) {
            char token = expression.charAt(i);

            if (Character.isDigit(token) || Character.isLetter(token)) {
                output = output + token;
            }
            else if (Nov08.isOperator(token)) {
                if (!stack.isEmpty() && Nov08.precedence(token) <= Nov08.precedence(stack.peek().value)) {
                    output = output + stack.pop().value;
                }
                stack.push(token);
            }
            else if (token == '(') {
                stack.push(token);
            }
            else if (token == ')') {
                while (!stack.isEmpty() && stack.peek().value != '(') {
                    output = output + stack.pop().value;
                }
                stack.pop();
            }
        }

        while (!stack.isEmpty()) {
            output = output + stack.pop().value;
        }
        return output;
    }

    public static String reverseString(String input) {
        String output = "";

        for (int i = (input.length() - 1); i >= 0; i--) {
            output = output + input.charAt(i);
        }
        return output;
    }

    public static String infixToPrefix(String expression) {
        String reversedExpression = Nov08.reverseString(expression);

        String postfix = "";
        Stack stack = new Stack();
        for (int i = 0; i < reversedExpression.length(); i++) {
            char token = reversedExpression.charAt(i);

            if (Character.isDigit(token) || Character.isLetter(token)) {
                postfix = postfix + token;
            }
            else if (Nov08.isOperator(token)) {
                if (!stack.isEmpty() && Nov08.precedence(token) < Nov08.precedence(stack.peek().value)) {
                    postfix = postfix + stack.pop().value;
                }
                stack.push(token);
            }
            else if (token == ')') {
                stack.push(token);
            }
            else if (token == '(') {
                while (!stack.isEmpty() && stack.peek().value != ')') {
                    postfix = postfix + stack.pop().value;
                }
                stack.pop();
            }
        }

        while (!stack.isEmpty()) {
            postfix = postfix + stack.pop().value;
        }

        String result = Nov08.reverseString(postfix);
        
        return result;
    }

    public static boolean isOperator(char token) {
        if (token == '+' ||
                token == '-' ||
                token == '*' ||
                token == '/' ||
                token == '%') {
            
            return true;
        }
        return false;
    }

    public static int precedence(char token) {
        if (token == '+' || token == '-') {
            return 1;
        }
        else if (token == '*' || token == '/' || token == '%') {
            return 2;
        }
        else {
            return -1;
        }
    }
}