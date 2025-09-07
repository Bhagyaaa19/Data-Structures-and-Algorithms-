import java.util.Stack;

public class StackApplications1 {

    public static String infixToPostFix(String expression) {
        Stack<Character> tempStack = new Stack<Character>(); // its called character here TODO:
        String postFix = "";
        for (char element : expression.toCharArray()) {

            if (element == '+' || element == '-' || element == '*' || element == '/') {
                if (tempStack.isEmpty()) {
                    tempStack.push(element); // when the stack is empty we push
                } else if (element == '*' || element == '/') {
                    while (!tempStack.isEmpty() && tempStack.peek() != '+' && tempStack.peek() != '-'
                            && tempStack.peek() != '(') {
                        // conditions for when we pop
                        postFix = postFix + tempStack.pop();
                    }
                    tempStack.push(element);
                } else if (element == '+' || element == '-') {
                    while (!tempStack.isEmpty() && tempStack.peek() != '(') { // in here, the isEMpty should come forst, if not theres an exception as EmptyStackException. Also non of the elments can have priority higher than + and - TODO: 
                              // is Empty always comes first        TODO:                 
                        // write the coditions for when we pop
                        postFix = postFix + tempStack.pop();
                    }
                    tempStack.push(element);

                }
            }

            else if (element == '(') {
                tempStack.push(element);
            }

            else if (element == ')') {
                while (tempStack.peek() != '(') {
                    postFix = postFix + tempStack.pop();
                }
                tempStack.pop();
            }

            else {
                postFix = postFix + element;
            }
        }
        while (!tempStack.isEmpty()) {
            postFix = postFix + tempStack.pop();
        }

        return postFix;
    }

    public static double evaluateExpression(String expression){ //the output is Double type| gets exceptions if whitespace included  TODO:
        Stack<String> tempStack = new Stack<String>();
        for (char element : expression.toCharArray()){ // reads from left to right
            if (Character.isWhitespace(element)) {
                // Skip whitespace characters
                continue;
            }
            else if ( element =='+' || element =='-' || element =='*' || element =='/'){
                double operand2 = Double.parseDouble(tempStack.pop());
                //System.out.println("o1:" +operand2);
                double operand1 = Double.parseDouble(tempStack.pop());
                //System.out.println("O2: "+operand1);
                double result = 0;
                if( element == '+'){
                    result = operand1 + operand2;
                }
                else if( element == '-'){
                    result = operand1 - operand2; // its 1-2 always TODO:
                }
                else if( element == '*'){
                    result = operand1 * operand2;
                }
                else if ( element == '/'){
                    result = operand1 / operand2;
                }

                tempStack.push(String.valueOf(result));
                //System.out.println("r: " + result);

            }
            else{ // push all operands to the stack as it is
                tempStack.push(String.valueOf(element)); // we push the operands as strings TODO:
            }
        }

        return Double.parseDouble(tempStack.pop());
    }

    public static void main(String[] args) {
        // one limitation of the code is that we can only go from 0 to 9. 12 will be read as 1 and 2 TODO:
        System.out.println("hello:");
        System.out.println("answer: " + infixToPostFix("2+5-(2*5+3)/3"));
        //System.out.println(evaluateExpression(infixToPostFix("2 + 5 - (2 * 5 + 3) / 10")));
        System.out.println(evaluateExpression(" 2 5+25*3+3/-"));
    }
}
