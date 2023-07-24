package tinycc.implementation.expression.unaryexpression;

import tinycc.diagnostic.Diagnostic;
import tinycc.implementation.expression.Expression;
import tinycc.implementation.type.Type;
import tinycc.parser.Token;

public class UnaryExpression extends Expression{

    private boolean postfix;
    private Expression operand;
    private Token operator;

    public UnaryExpression(Token operator, boolean postfix, Expression operand) {
        this.operand = operand;
        this.operator = operator;
        this.postfix = postfix;
    }

    public Expression getOperand() {
        return operand;
    }

    public Token getOperator() {
        return operator;
    }
    
    public boolean getpostfix(){
        return postfix;
    }
    
    @Override
    public String toString() {
         return "Unary_" + operator + "[" + operand.toString() + "]";
    }

    @Override
    public Type gettype(Diagnostic diagnostic) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'gettype'");
    }

}