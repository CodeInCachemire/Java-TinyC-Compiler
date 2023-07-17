package tinycc.implementation.expression.binaryexpression;

import tinycc.implementation.expression.Expression;
import tinycc.parser.Token;

public class addexpression extends binaryexpression{

        //simply just do create super which cre
        public addexpression(Expression leftOperand, Expression rightOperand,Token operator ) {
                super(leftOperand, rightOperand, operator);
        }
    
}


