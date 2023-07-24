package tinycc.implementation.expression.unaryexpression;

import tinycc.implementation.expression.Expression;
import tinycc.implementation.expression.PrimaryExpression.Identifier;
import tinycc.parser.Token;

public class AddressOf extends UnaryExpression {
   
    public AddressOf(Token operator, boolean postfix, Expression operand) {
        super(operator, postfix, operand);
    }

    public boolean isLValue() {
        // The expression is an L-value if it is an identifier
        return getOperand() instanceof Identifier;
    }

}

