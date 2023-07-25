package tinycc.implementation.expression.PrimaryExpression;

import tinycc.parser.Token;

public class StringLiteral extends PrimaryExpression{

    private Token value;

    public StringLiteral(Token token) {
        this.value = token;
    }

    @Override
    public String toString() {
        return "Const_" + value.toString() ;
    }
    
}
