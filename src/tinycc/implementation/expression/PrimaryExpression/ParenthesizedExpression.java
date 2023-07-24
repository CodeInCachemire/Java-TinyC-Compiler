package tinycc.implementation.expression.PrimaryExpression;

import tinycc.diagnostic.Diagnostic;
import tinycc.implementation.expression.Expression;
import tinycc.implementation.type.Type;
import tinycc.parser.Token;

public class ParenthesizedExpression extends PrimaryExpression {
    private Expression innerExpression;

    public ParenthesizedExpression(Expression innerExpression) {
        this.innerExpression = innerExpression;
    }

    public Expression getInnerExpression() {
        return innerExpression;
    }

    @Override
    public String toString() {
        return "(" + innerExpression.toString() + ")";
    }

    @Override
    public Type gettype(Diagnostic diagnostic) {
        // The type of the parenthesized expression is the type of the inner expression.
        return innerExpression.gettype(diagnostic);
    }
}
