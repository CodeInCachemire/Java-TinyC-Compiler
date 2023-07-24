package tinycc.implementation.expression.binaryexpression;

import tinycc.diagnostic.Diagnostic;
import tinycc.implementation.expression.Expression;
import tinycc.implementation.type.IntegerType;
import tinycc.implementation.type.Type;
import tinycc.parser.Token;
import tinycc.parser.TokenKind;

public class divormulexpression extends binaryexpression{

        public divormulexpression(Expression leftOperand, Expression rightOperand,Token operator ) {
            super(leftOperand, rightOperand, operator);
        }

        @Override
        public Type gettype(Diagnostic diagnostic) 
        {       
            if(getOperator().getKind()==TokenKind.SLASH){
                Type leftType = getLeftOperand().gettype(diagnostic);
                Type rightType = getRightOperand().gettype(diagnostic);

                if (leftType instanceof IntegerType && rightType instanceof IntegerType) {
                // Case: Integer + Integer -> Result: int
                return leftType;
                }else {
                // Invalid operands for addition
                    diagnostic.printError(getOperator(),"Invalid operands to '+' operator: + %s and  + %s",leftType.toString(),rightType.toString());
                    return null;
                }
            }else{
                diagnostic.printError(getOperator(),"Invalid operands to '+' operator: + %s and  + %s");
                    return null;
            }
        }
    
}
