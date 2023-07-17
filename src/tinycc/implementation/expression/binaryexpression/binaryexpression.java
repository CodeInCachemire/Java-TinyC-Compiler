package tinycc.implementation.expression.binaryexpression;

import tinycc.implementation.expression.Expression;
import tinycc.parser.Token;

public class binaryexpression extends Expression{
    private Expression leftOperand;
    private Expression rightOperand;
    private Token operator;
//just follows syntax in pdf
    public binaryexpression(Expression leftExpression, Expression rightExpression, Token operator) {
        this.leftOperand = leftExpression;
        this.rightOperand = rightExpression;
        this.operator = operator;
    }

    public Expression getLeftOperand() {
        return leftOperand;
    }

    public Expression getRightOperand() {
        return rightOperand;
    }

    public Token getOperator() {
        return operator;
    }
//syntax from pdf
//Binary operations are printed as Binary_op[left, right]. Note that in TinyC, assignments are treated
//as binary expression statements, so they follow this syntax as well. Binary_ +[ Const_2 , Var_x ] Binary_ =[ Var_y , Const_0 ]
    @Override
    public String toString() {
        return "Binary_" + operator.toString() + "[" + leftOperand.toString() + "," + rightOperand.toString() + "]";
    }
    

    
}
