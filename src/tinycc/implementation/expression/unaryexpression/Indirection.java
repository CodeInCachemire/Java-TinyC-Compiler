package tinycc.implementation.expression.unaryexpression;

import tinycc.diagnostic.Diagnostic;
import tinycc.diagnostic.Locatable;
import tinycc.implementation.expression.Expression;
import tinycc.parser.Token;

public class Indirection extends UnaryExpression{
    Diagnostic diagnostic;
    Locatable location;

    public Indirection(Token operator, boolean postfix, Expression operand) {
        super(operator, postfix, operand);
    }

    public boolean isLValue() {
        return true; // Dereference expression is an L-value
    }
    
}
