/*
 * Interpreter Pattern
 * Defines a simple grammar and interprets expressions.
 */
interface Expression {
    int interpret();
}

// Represents a number
class NumberExpression implements Expression {

    int number;

    NumberExpression(int number) {
        this.number = number;
    }

    public int interpret() {
        return number;
    }
}

// Addition expression
class AddExpression implements Expression {

    Expression left;
    Expression right;

    AddExpression(Expression left, Expression right) {
        this.left = left;
        this.right = right;
    }

    public int interpret() {
        return left.interpret() + right.interpret();
    }
}

// Subtraction expression
class SubtractExpression implements Expression {

    Expression left;
    Expression right;

    SubtractExpression(Expression left, Expression right) {
        this.left = left;
        this.right = right;
    }

    public int interpret() {
        return left.interpret() - right.interpret();
    }
}

public class InterpreterPattern {
    public static void main(String[] args) {

        // Represents the expression: 10 + 5 - 3
        Expression expression = new SubtractExpression(
                new AddExpression(
                        new NumberExpression(10),
                        new NumberExpression(5)
                ),
                new NumberExpression(3)
        );

        System.out.println("Result: " + expression.interpret());
    }
}