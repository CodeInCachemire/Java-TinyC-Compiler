package tinycc.implementation.expression.PrimaryExpression;

import tinycc.diagnostic.Diagnostic;
import tinycc.implementation.type.Type;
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

    @Override
    public Type checkType(Diagnostic diagnostic) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'checkType'");
    }
    
}
