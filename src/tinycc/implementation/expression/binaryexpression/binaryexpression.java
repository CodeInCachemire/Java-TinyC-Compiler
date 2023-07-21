package tinycc.implementation.expression.binaryexpression;

import tinycc.diagnostic.Diagnostic;
import tinycc.diagnostic.Locatable;
import tinycc.implementation.expression.Expression;
import tinycc.implementation.expression.PrimaryExpression.IntConstant;
import tinycc.implementation.type.PointerType;
import tinycc.implementation.type.Type;
import tinycc.implementation.type.basetype;
import tinycc.parser.Token;
import tinycc.parser.TokenKind;


public class binaryexpression extends Expression{
    private Expression leftOperand;
    private Expression rightOperand;
    private Token operator;
    private Locatable location;
//just follows syntax in pdf
    public binaryexpression(Expression leftExpression, Expression rightExpression, Token operator) {
        this.leftOperand = leftExpression;
        this.rightOperand = rightExpression;
        this.operator = operator;
    }

    public Expression getLeftOperand() {
        return leftOperand;
    }

    public Expression getRightOperand() {
        return rightOperand;
    }

    public Token getOperator() {
        return operator;
    }

    public Locatable getlocation(){
        return location;
    }


    //syntax from pdf
    //Binary operations are printed as Binary_op[left, right]. Note that in TinyC, assignments are treated
    //as binary expression statements, so they follow this syntax as well. Binary_ +[ Const_2 , Var_x ] Binary_ =[ Var_y , Const_0 ]
    @Override
    public String toString() {
        return "Binary_" + operator.toString() + "[" + leftOperand.toString() + "," + rightOperand.toString() + "]";
    }

    public Type checkType(Diagnostic diagnostic) 
    {
        // Perform type checking logic and return the appropriate type based on the operator.getKind() and operands
        
        // Get the types of the left and right operands
        Type leftType = (leftOperand).checkType(diagnostic);
        Type rightType = (rightOperand).checkType(diagnostic);
        // Determine the resulting type based on the operator.getKind() and operand types
        if (operator.getKind() == TokenKind.PLUS || operator.getKind() == TokenKind.MINUS || operator.getKind() == TokenKind.ASTERISK || operator.getKind() == TokenKind.SLASH) 
        {
            // Assuming both operands have the same type for arithmetic operator.getKind()s (+, -, *, /)
            if (leftType.isInt() && rightType.isInt()) {
                return leftType;
            } else if (leftType.isPointerType() && rightType.isInt()) {
                return leftType; // Pointer type remains the same
            } else if (leftType.isInt() &&  rightType instanceof PointerType) {
                return rightType; // Pointer type remains the same
            } else {
                // Handle type mismatch error
                diagnostic.printError(location,"Type mismatch"); // Or throw an exception
            }
        }else{
            throw new IllegalArgumentException("Unknown operator");
        }
        return rightType;
        
    }

      
}



