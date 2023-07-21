package tinycc.implementation.expression.unaryexpression;

import tinycc.diagnostic.Diagnostic;
import tinycc.diagnostic.Locatable;
import tinycc.implementation.expression.Expression;
import tinycc.implementation.type.Type;
import tinycc.parser.Token;

public class SizeOfOperator extends UnaryExpression {
    private boolean postfix;
    private Expression operand;
    private Token operator;
    private Locatable location;

    public SizeOfOperator(Expression operand,boolean postfix, Token operator) {
        super(operator,postfix, operand);
        this.operand=operand;
    }

    @Override
    public Type checkType(Diagnostic diagnostic) {
        // Perform type checking logic for the sizeof operator
        Type operandType = getOperand().checkType(diagnostic);

        // The result of the sizeof operator is always an integer (int)
        return operandType;
    }
}
