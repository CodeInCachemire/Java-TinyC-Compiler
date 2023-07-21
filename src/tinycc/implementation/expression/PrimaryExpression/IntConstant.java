package tinycc.implementation.expression.PrimaryExpression;

import tinycc.diagnostic.Diagnostic;
import tinycc.implementation.type.Type;
import tinycc.parser.Token;

public class IntConstant extends PrimaryExpression{
    private Token value;

    public Token getToken() {
        return value;
    }

    public IntConstant(Token token) {
        
        this.value=token;
    }



    @Override
    public String toString() {
        return "Const_" + value.toString();
    }

    @Override
    public Type checkType(Diagnostic diagnostic) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'checkType'");
    }
    
}
