package tinycc.implementation.expression.binaryexpression;

import tinycc.implementation.expression.Expression;
import tinycc.parser.Token;

public class divexpression extends binaryexpression{

        public divexpression(Expression leftOperand, Expression rightOperand,Token operator ) {
            super(leftOperand, rightOperand, operator);
        }

        //every operator same shit
    
}
