package tinycc.implementation.expression.binaryexpression;

import tinycc.implementation.expression.Expression;
import tinycc.parser.Token;

public class subexpression extends binaryexpression{

        public subexpression(Expression leftOperand, Expression rightOperand,Token operator ) {
            super(leftOperand, rightOperand, operator);
        }
    
}

