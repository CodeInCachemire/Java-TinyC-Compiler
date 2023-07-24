package tinycc.implementation.expression.binaryexpression;

import tinycc.diagnostic.Diagnostic;
import tinycc.implementation.expression.Expression;
import tinycc.implementation.type.IntegerType;
import tinycc.implementation.type.PointerType;
import tinycc.implementation.type.ScalarType;
import tinycc.implementation.type.Type;
import tinycc.parser.Token;

public class addexpression extends binaryexpression{

        //simply just do create super which cre
        public addexpression(Expression leftOperand, Expression rightOperand,Token operator ) {
                super(leftOperand, rightOperand, operator);
        }

        @Override
        public Type gettype(Diagnostic diagnostic) 
        {       
                Type leftType = getLeftOperand().gettype(diagnostic);
                Type rightType = getRightOperand().gettype(diagnostic);

                if (leftType instanceof IntegerType && rightType instanceof IntegerType) {
                // Case: Integer + Integer -> Result: int
                return leftType;
                } else if (leftType instanceof PointerType && leftType.isCompletetype() && rightType instanceof IntegerType) {
                // Case: Pointer + Integer -> Result: Pointer to complete type
                return leftType;
                } else if (leftType instanceof IntegerType && rightType instanceof PointerType && rightType.isCompletetype()) {
                // Case: Integer + Pointer -> Result: Pointer to complete type
                return rightType;
                } else {
                // Invalid operands for addition
                diagnostic.printError(getOperator(),"Invalid operands to '+' operator: + %s and  + %s",leftType.toString(),rightType.toString());
                return null;
                }
        }       

    
}


