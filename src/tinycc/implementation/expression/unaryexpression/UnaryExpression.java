package tinycc.implementation.expression.unaryexpression;

import tinycc.diagnostic.Diagnostic;
import tinycc.diagnostic.Locatable;
import tinycc.implementation.expression.Expression;
import tinycc.implementation.expression.PrimaryExpression.IntConstant;
import tinycc.implementation.type.PointerType;
import tinycc.implementation.type.Type;
import tinycc.parser.Token;
import tinycc.parser.TokenKind;

public class UnaryExpression extends Expression{

    private boolean postfix;
    private Expression operand;
    private Token operator;
    private Locatable location;

    public UnaryExpression(Token operator, boolean postfix, Expression operand) {
        this.operand = operand;
        this.operator = operator;
        this.postfix = postfix;
    }

    public Expression getOperand() {
        return operand;
    }

    public Token getOperator() {
        return operator;
    }
    
    public boolean getpostfix(){
        return postfix;
    }
    
    
    @Override
    public String toString() {
         return "Unary_" + operator + "[" + operand.toString() + "]";
    }

    @Override
    public Type checkType(Diagnostic diagnostic) {
    Type operandType = operand.checkType(diagnostic);

    if (operator.getKind() == TokenKind.ASTERISK) {
        // Unary * operator requires an operand of pointer type
        if (!operandType.isPointerType()) {
            diagnostic.printError(location, "Unary * operator requires an operand of pointer type");
        }
        // The resulting type is the base type of the pointer
        if (operandType instanceof PointerType) {
            return ((PointerType) operandType).getBaseType();
        }
    } else if (operator.getKind() == TokenKind.AND) {
        // Unary & operator requires an L-value operand of complete type
        if (!operandType.isLValue()) {
            diagnostic.printError(location, "Unary & operator requires an L-value operand");
        }
        if (!operandType.isCompleteType()) {
            diagnostic.printError(location, "Unary & operator requires an operand of complete type");
        }
        // The resulting type is a pointer to the operand type
        return new PointerType(operandType);
    } else if (operator.getKind() == TokenKind.SIZEOF) {
        // Unary sizeof operator requires an operand of complete type (except for string literals)
        if (operandType instanceof PointerType) {
            // If the operand is a pointer type, sizeof returns the size of the pointer
            return operandType;
        } else if (true) {
            // If the operand is an array type, sizeof returns the size of the array
            // (size in bytes)
            return operandType;
        } else if (!operandType.isCompleteType() && !(operand instanceof IntConstant)) {
            // If the operand is not a complete type (except for string literals), report an error
            diagnostic.printError(location, "Unary sizeof operator requires an operand of complete type");
        }
        // The resulting type is int
        return null;
    } else {
        // Handle other unary operators (if any)
        // ...
    }

    throw new UnsupportedOperationException("Unknown operator");


    }

}