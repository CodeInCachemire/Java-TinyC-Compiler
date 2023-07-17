package tinycc.implementation.statement;

import tinycc.diagnostic.Locatable;
import tinycc.implementation.expression.Expression;

public class ExpressionStatement extends Statement {
    private final Expression expression;
    private Locatable location;

    public ExpressionStatement(Expression expression, Locatable locatio) {
        this.location=locatio;
        this.expression = expression;
    }

    public Expression getExpression() {
        return expression;
    }

    public Locatable getLocation() {
        return location;
    }

    @Override
    public String toString() {
        return expression.toString();
    }
}
