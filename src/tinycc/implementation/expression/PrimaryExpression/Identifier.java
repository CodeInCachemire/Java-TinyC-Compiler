package tinycc.implementation.expression.PrimaryExpression;

import tinycc.diagnostic.Diagnostic;
import tinycc.diagnostic.Locatable;
import tinycc.implementation.type.IntegerType;
import tinycc.implementation.type.Type;
import tinycc.parser.Token;
import tinycc.parser.TokenKind;

public class Identifier extends PrimaryExpression{
    private Token identifier;
    private Locatable location;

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
    public Type gettype(Diagnostic diagnostic) {
        if(identifier.getKind()==TokenKind.VOID)
         diagnostic.printError(identifier, null);
        
        if(identifier.getKind()==TokenKind.INT){
            return new IntegerType(TokenKind.INT);
        }
        if(identifier.getKind()==TokenKind.CHAR)
            return new IntegerType(TokenKind.CHAR);
        
        diagnostic.printError(location,"Somethingweird");
        return null;
    }
}
