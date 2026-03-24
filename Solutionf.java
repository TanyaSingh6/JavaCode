package String;

import java.util.*;

public class Solutionf {

    static Map<String, String> patternToSymbol = new HashMap<>();
    static String[] digits = new String[10];
    static String[] operators = new String[5];
    static final String[] SYMBOLS = {"||", "&&", "!", "(", ")"};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read 7-segment digits 0-9
        String[] segmentLines = new String[3];
        for (int i = 0; i < 3; i++)
            segmentLines[i] = sc.nextLine();

        for (int d = 0; d < 10; d++)
            digits[d] = extractPattern(segmentLines, d);

        // Map digit patterns to digit characters
        for (int i = 0; i < 10; i++)
            patternToSymbol.put(digits[i], String.valueOf(i));

        // Read 7-segment operators and brackets
        for (int i = 0; i < 3; i++)
            segmentLines[i] = sc.nextLine();

        for (int i = 0; i < 5; i++)
            operators[i] = extractPattern(segmentLines, i);

        // Map operator patterns
        for (int i = 0; i < 5; i++)
            patternToSymbol.put(operators[i], SYMBOLS[i]);

        // Read expression
        segmentLines = new String[3];
        for (int i = 0; i < 3; i++)
            segmentLines[i] = sc.nextLine();

        List<String> tokens = tokenizeExpression(segmentLines);
        List<String> binaryTokens = convertNumbersToBinary(tokens);

        int result = evaluateExpression(binaryTokens);
        System.out.println(result);
    }

    // Extract 3x3 pattern as single string with no spaces
    static String extractPattern(String[] lines, int index) {
        StringBuilder sb = new StringBuilder();
        for (String line : lines) {
            int start = index * 3;
            sb.append(line.substring(start, start + 3));
        }
        return sb.toString();
    }

    // Tokenize the expression
    static List<String> tokenizeExpression(String[] segmentLines) {
        int length = segmentLines[0].length() / 3;
        List<String> tokens = new ArrayList<>();
        StringBuilder currentToken = new StringBuilder();

        for (int i = 0; i < length; i++) {
            String pattern = extractPattern(segmentLines, i);
            String symbol = patternToSymbol.get(pattern);

            if (symbol.matches("\\d")) {
                currentToken.append(symbol);
            } else {
                if (currentToken.length() > 0) {
                    tokens.add(currentToken.toString());
                    currentToken.setLength(0);
                }
                tokens.add(symbol);
            }
        }
        if (currentToken.length() > 0)
            tokens.add(currentToken.toString());
        return tokens;
    }

    // Convert numbers to binary string
    static List<String> convertNumbersToBinary(List<String> tokens) {
        List<String> result = new ArrayList<>();
        for (String token : tokens) {
            if (token.matches("\\d+")) {
                StringBuilder binary = new StringBuilder();
                for (char c : token.toCharArray()) {
                    int digit = c - '0';
                    binary.append(digits[digit].replace(' ', '0').replace('_', '1').replace('|', '1'));
                }
                result.add(binary.toString());
            } else {
                result.add(token);
            }
        }
        return result;
    }

    // Evaluate binary expression
    static int evaluateExpression(List<String> tokens) {
        Stack<String> ops = new Stack<>();
        Stack<String> vals = new Stack<>();

        for (String token : tokens) {
            if (token.equals("(")) {
                ops.push(token);
            } else if (token.equals(")")) {
                while (!ops.peek().equals("("))
                    processOp(ops, vals);
                ops.pop();
            } else if (token.equals("!")) {
                ops.push(token);
            } else if (token.equals("||") || token.equals("&&")) {
                while (!ops.isEmpty() && precedence(ops.peek()) >= precedence(token))
                    processOp(ops, vals);
                ops.push(token);
            } else { // binary value
                vals.push(token);
            }
        }
        while (!ops.isEmpty())
            processOp(ops, vals);

        return binaryToDecimal(vals.pop());
    }
    static void processOp(Stack<String> ops, Stack<String> vals) {
        String op = ops.pop();
        String a, b;

        if (op.equals("!")) {
            a = vals.pop();
            vals.push(not(a));
        } else {
            b = vals.pop();
            a = vals.pop();
            if (op.equals("||"))
                vals.push(or(a, b));
            else if (op.equals("&&"))
                vals.push(and(a, b));
        }
    }

    static String not(String a) {
        StringBuilder sb = new StringBuilder();
        for (char c : a.toCharArray())
            sb.append(c == '1' ? '0' : '1');
        return sb.toString();
    }

    static String or(String a, String b) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < a.length(); i++)
            sb.append(a.charAt(i) == '1' || b.charAt(i) == '1' ? '1' : '0');
        return sb.toString();
    }
    static String and(String a, String b) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < a.length(); i++)
            sb.append(a.charAt(i) == '1' && b.charAt(i) == '1' ? '1' : '0');
        return sb.toString();
    }
    static int precedence(String op) {
        switch (op) {
            case "!": return 3;
            case "||": return 1;
            case "&&": return 2;
        }
        return 0;
    }
    static int binaryToDecimal(String binary) {
        return Integer.parseInt(binary, 2);
    }
}
