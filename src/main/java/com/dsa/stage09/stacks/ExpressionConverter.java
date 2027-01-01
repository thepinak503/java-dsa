package com.dsa.stage09.stacks;

import java.util.ArrayList;
import java.util.List;

public class ExpressionConverter {

    public String infixToPostfix(String expression) {
        if (expression == null) {
            throw new IllegalArgumentException("Expression must not be null");
        }
        List<String> output = new ArrayList<>();
        ArrayStack operators = new ArrayStack();
        boolean expectOperand = true;
        boolean sawToken = false;
        int index = 0;
        int length = expression.length();
        while (index < length) {
            char current = expression.charAt(index);
            if (Character.isWhitespace(current)) {
                index++;
            } else if (Character.isDigit(current)) {
                if (!expectOperand) {
                    throw new IllegalArgumentException("Missing operator before number");
                }
                int start = index;
                while (index < length && Character.isDigit(expression.charAt(index))) {
                    index++;
                }
                output.add(expression.substring(start, index));
                expectOperand = false;
                sawToken = true;
            } else if (current == '(') {
                if (!expectOperand) {
                    throw new IllegalArgumentException("Missing operator before opening parenthesis");
                }
                operators.push(current);
                expectOperand = true;
                sawToken = true;
                index++;
            } else if (current == ')') {
                if (expectOperand) {
                    throw new IllegalArgumentException("Empty or incomplete parentheses");
                }
                while (!operators.isEmpty() && operators.peek() != '(') {
                    output.add(String.valueOf((char) operators.pop()));
                }
                if (operators.isEmpty()) {
                    throw new IllegalArgumentException("Mismatched parentheses");
                }
                operators.pop();
                expectOperand = false;
                sawToken = true;
                index++;
            } else if (isOperator(current)) {
                if (expectOperand) {
                    if (current == '-') {
                        pushOperator(operators, 'u', output);
                        sawToken = true;
                        index++;
                    } else {
                        throw new IllegalArgumentException("Unexpected operator");
                    }
                } else {
                    pushOperator(operators, current, output);
                    expectOperand = true;
                    sawToken = true;
                    index++;
                }
            } else {
                throw new IllegalArgumentException("Unsupported character: " + current);
            }
        }
        if (!sawToken || expectOperand) {
            throw new IllegalArgumentException("Incomplete expression");
        }
        while (!operators.isEmpty()) {
            int operator = operators.pop();
            if (operator == '(') {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            output.add(String.valueOf((char) operator));
        }
        return String.join(" ", output);
    }

    public int evaluatePostfix(String postfix) {
        if (postfix == null) {
            throw new IllegalArgumentException("Expression must not be null");
        }
        String trimmed = postfix.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException("Expression must not be empty");
        }
        String[] tokens = trimmed.split("\\s+");
        ArrayStack stack = new ArrayStack();
        for (String token : tokens) {
            if (token.equals("u")) {
                if (stack.isEmpty()) {
                    throw new IllegalArgumentException("Invalid postfix expression");
                }
                stack.push(-stack.pop());
            } else if (isBinaryOperatorToken(token)) {
                if (stack.size() < 2) {
                    throw new IllegalArgumentException("Invalid postfix expression");
                }
                int right = stack.pop();
                int left = stack.pop();
                stack.push(apply(left, token.charAt(0), right));
            } else {
                stack.push(parseInteger(token));
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid postfix expression");
        }
        return stack.pop();
    }

    public int evaluatePrefix(String prefix) {
        if (prefix == null) {
            throw new IllegalArgumentException("Expression must not be null");
        }
        String trimmed = prefix.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException("Expression must not be empty");
        }
        String[] tokens = trimmed.split("\\s+");
        ArrayStack stack = new ArrayStack();
        for (int i = tokens.length - 1; i >= 0; i--) {
            String token = tokens[i];
            if (isBinaryOperatorToken(token)) {
                if (stack.size() < 2) {
                    throw new IllegalArgumentException("Invalid prefix expression");
                }
                int left = stack.pop();
                int right = stack.pop();
                stack.push(apply(left, token.charAt(0), right));
            } else {
                stack.push(parseInteger(token));
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid prefix expression");
        }
        return stack.pop();
    }

    private void pushOperator(ArrayStack operators, char current, List<String> output) {
        while (!operators.isEmpty()) {
            char top = (char) operators.peek();
            if (top == '(') {
                break;
            }
            int topPrecedence = precedence(top);
            int currentPrecedence = precedence(current);
            boolean rightAssociative = current == 'u';
            if (topPrecedence > currentPrecedence
                    || (topPrecedence == currentPrecedence && !rightAssociative)) {
                output.add(String.valueOf((char) operators.pop()));
            } else {
                break;
            }
        }
        operators.push(current);
    }

    private int precedence(char operator) {
        if (operator == 'u') {
            return 3;
        }
        if (operator == '*' || operator == '/' || operator == '%') {
            return 2;
        }
        return 1;
    }

    private boolean isOperator(char value) {
        return value == '+' || value == '-' || value == '*' || value == '/' || value == '%';
    }

    private boolean isBinaryOperatorToken(String token) {
        return token.length() == 1 && isOperator(token.charAt(0));
    }

    private int parseInteger(String token) {
        try {
            return Integer.parseInt(token);
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("Invalid token: " + token);
        }
    }

    private int apply(int left, char operator, int right) {
        if (operator == '+') {
            return left + right;
        }
        if (operator == '-') {
            return left - right;
        }
        if (operator == '*') {
            return left * right;
        }
        if (operator == '/') {
            return left / right;
        }
        return left % right;
    }
}
