package tinycc.implementation.expression.binaryexpression;

import tinycc.diagnostic.Diagnostic;
import tinycc.implementation.expression.Expression;
import tinycc.implementation.expression.PrimaryExpression.IntConstant;
import tinycc.implementation.type.IntegerType;
import tinycc.implementation.type.PointerType;
import tinycc.implementation.type.Type;
import tinycc.parser.Token;
import tinycc.parser.TokenKind;

public class equalnotequalexpression extends binaryexpression{

        //simply just do create super which cre
        public equalnotequalexpression(Expression leftOperand, Expression rightOperand,Token operator ) {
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
                } else if (leftType instanceof PointerType && rightType instanceof PointerType && leftType.getPointerType()==rightType.getPointerType()) 
                {
                // Case: Pointer + Integer -> Result: Pointer to complete type
                        if (leftType.getPointerType()==rightType.getPointerType()||(leftType instanceof PointerType && ((PointerType) leftType).isVoidPointer())||
                        (rightType instanceof PointerType && ((PointerType) rightType).isVoidPointer()) ||
                        (leftType instanceof PointerType && rightType instanceof PointerType && rightType.getPointerType()== null) ||
                        (rightType instanceof PointerType && leftType instanceof PointerType && leftType.getPointerType()== null)) 
                        {
                                return new IntegerType(TokenKind.INT);
                        }else{
                                diagnostic.printError(getOperator(), "Invalid operands for '!=' operator: ");
                                return null;
                        }
                } else 
                {
                                // Invalid operands for addition
                                diagnostic.printError(getOperator(),"Invalid operands to '+' operator: + %s and  + %s",leftType.toString(),rightType.toString());
                                return null;
                }
        }
}  
