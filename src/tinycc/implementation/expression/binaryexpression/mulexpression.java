package tinycc.implementation.expression.binaryexpression;

import tinycc.implementation.expression.Expression;
import tinycc.parser.Token;

public class mulexpression extends binaryexpression{

        public mulexpression(Expression leftOperand, Expression rightOperand,Token operator ) {
            super(leftOperand, rightOperand, operator);
        }
    
}
