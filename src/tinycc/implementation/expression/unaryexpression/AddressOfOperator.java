package tinycc.implementation.expression.unaryexpression;

import tinycc.diagnostic.Diagnostic;
import tinycc.diagnostic.Locatable;
import tinycc.implementation.expression.Expression;
import tinycc.implementation.type.PointerType;
import tinycc.implementation.type.Type;
import tinycc.parser.Token;

public class AddressOfOperator extends UnaryExpression {
    private boolean postfix;
    private Expression operand;
    private Token operator;
    private Locatable location;

    public AddressOfOperator(Expression operand,boolean postfix, Token operator) {
        super(operator,postfix, operand);
        this.operand=operand;
    }

    @Override
    public Type checkType(Diagnostic diagnostic) {
        // Perform type checking logic for the address-of operator
        Type operandType = getOperand().checkType(diagnostic);

        // The address-of operator requires an L-value
        // Otherwise, report an error
        if (operandType.isLValue()) {
            diagnostic.printError(location, "Address-of operator requires an L-value");
        }

        // The result of the address-of operator is a pointer to the operand's type
        return new PointerType(operandType);
    }
    public boolean isLValue() {
        // The operand of the address-of operator is an L-value
        return true;
    }
}
