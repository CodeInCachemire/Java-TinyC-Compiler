package tinycc.implementation.expression.PrimaryExpression;

import tinycc.parser.Token;

public class Identifier extends PrimaryExpression{
    private Token identifier;

    public Token getToken() {
        return identifier;
    }
    public Identifier(Token token) {
        this.identifier=token;
    }
    
    @Override
    public String toString() {
        return "Var_" + identifier.toString();
    }
}
