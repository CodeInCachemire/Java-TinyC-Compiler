package tinycc.implementation.expression.binaryexpression;

import tinycc.diagnostic.Diagnostic;
import tinycc.implementation.expression.Expression;
import tinycc.logic.Type;
import tinycc.parser.Token;

public class addexpression extends binaryexpression {

    public addexpression(Expression leftOperand, Expression rightOperand, Token operator) {
        super(leftOperand, rightOperand, operator);
    }

    
}
