package tinycc.implementation.expression.binaryexpression;

import tinycc.diagnostic.Diagnostic;
import tinycc.implementation.expression.Expression;
import tinycc.implementation.type.IntegerType;
import tinycc.implementation.type.PointerType;
import tinycc.implementation.type.Type;
import tinycc.parser.Token;
import tinycc.parser.TokenKind;

public class allgreaterthanlessthan extends binaryexpression{

        public allgreaterthanlessthan(Expression leftExpression, Expression rightExpression, Token operator) {
        super(leftExpression, rightExpression, operator);
        }


        @Override
        public Type gettype(Diagnostic diagnostic) 
        {       
                Type leftType = getLeftOperand().gettype(diagnostic);
                Type rightType = getRightOperand().gettype(diagnostic);

                if (leftType instanceof IntegerType && rightType instanceof IntegerType) {
                // Case: Integer + Integer -> Result: int
                return leftType;
                } else if (leftType instanceof PointerType && rightType instanceof PointerType && leftType.getPointerType()==rightType.getPointerType()) {
                // Case: Pointer + Integer -> Result: Pointer to complete type
                        return new IntegerType(TokenKind.INT);
                } else {
                // Invalid operands for addition
                        diagnostic.printError(getOperator(),"Invalid operands to '+' operator: + %s and  + %s",leftType.toString(),rightType.toString());
                return null;
                }
        }  
        
}