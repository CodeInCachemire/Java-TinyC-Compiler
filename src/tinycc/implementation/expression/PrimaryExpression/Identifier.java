package tinycc.implementation.expression.PrimaryExpression;

import tinycc.diagnostic.Diagnostic;
import tinycc.implementation.type.Type;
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
    @Override
    public Type checkType(Diagnostic diagnostic) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'checkType'");
    }
}
