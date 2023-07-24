package tinycc.implementation.expression.binaryexpression;

import tinycc.diagnostic.Diagnostic;
import tinycc.implementation.expression.Expression;
import tinycc.implementation.type.PointerType;
import tinycc.implementation.type.ScalarType;
import tinycc.implementation.type.Type;
import tinycc.parser.Token;

public class assignexpression extends binaryexpression {

    public assignexpression(Expression leftOperand, Expression rightOperand, Token operator) {
        super(leftOperand, rightOperand, operator);
    }

    @Override
    public Type gettype(Diagnostic diagnostic) {
        Type leftType = getLeftOperand().gettype(diagnostic);
        Type rightType = getRightOperand().gettype(diagnostic);

        // Check if the left operand is an assignable L-value (scalar type or pointer to complete type)
        if (leftType instanceof ScalarType || (leftType instanceof PointerType && ((PointerType) leftType).isCompletetype())) {
            // Check if one of the assignment rules is satisfied
            if (leftType.equals(rightType) ||
                (leftType instanceof ScalarType && rightType instanceof ScalarType) ||
                ((leftType instanceof PointerType || rightType instanceof PointerType) &&
                (leftType instanceof PointerType && ((PointerType) leftType).isVoidPointer() ||
                rightType instanceof PointerType && ((PointerType) rightType).isVoidPointer())) ||
                (leftType instanceof PointerType && rightType instanceof PointerType && rightType.getPointerType()== null)) {
                return leftType; // Result type is the type of the left operand
            } else {
                diagnostic.printError(getOperator(),"Invalid assignment: Incompatible types assign ");
                return null;
            }
        } else {
            diagnostic.printError(getOperator(),"Invalid left operand for assignment: " + leftType.toString());
            return null;
        }
    }
}

