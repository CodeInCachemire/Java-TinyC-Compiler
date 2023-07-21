package tinycc.implementation.expression.unaryexpression;

import tinycc.diagnostic.Diagnostic;
import tinycc.diagnostic.Locatable;
import tinycc.implementation.expression.Expression;
import tinycc.implementation.type.PointerType;
import tinycc.implementation.type.Type;
import tinycc.parser.Token;

public class PointerOperator extends UnaryExpression {
    private boolean postfix;
    private Expression operand;
    private Token operator;
    private Locatable location;

    public PointerOperator(Expression operand,boolean postfix, Token operator) {
        super(operator,postfix, operand);
        this.operand=operand;
    }
    
    @Override
    public Type checkType(Diagnostic diagnostic) {
        // Perform type checking logic for the pointer operator
        Type operandType = getOperand().checkType(diagnostic);

        // The pointer operator requires an object type (char, int, or pointer)
        // Otherwise, report an error
        if (!operandType.isCompleteType()) {
            diagnostic.printError(location, "Pointer operator requires an object type");
        }

        // The result of the pointer operator is a pointer to the operand's type
        return new PointerType(operandType);
    }
    
}
