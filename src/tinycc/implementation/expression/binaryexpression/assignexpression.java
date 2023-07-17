package tinycc.implementation.expression.binaryexpression;

import tinycc.implementation.expression.Expression;
import tinycc.parser.Token;

public class assignexpression extends binaryexpression{

    public assignexpression(Token operator, Expression leftOperand, Expression rightOperand) {
        super(leftOperand, rightOperand, operator);
        
    }
//do this for every operator basically
    
}
