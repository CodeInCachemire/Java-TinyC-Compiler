package tinycc.implementation.type;

import tinycc.parser.TokenKind;

public class basetype extends Type{

    private TokenKind typename;

    public basetype(TokenKind hippityhoppity)
    {
        this.typename=hippityhoppity;
    }

    public TokenKind getthetypename(){
        return typename;
    }

    

    @Override
    public String toString() {
        return "Type_" +typename;
    }
    
}
