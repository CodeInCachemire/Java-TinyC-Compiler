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
    
    @Override
    public boolean isInt()
    {
        return typename==TokenKind.INT || typename==TokenKind.CHAR;
    }

    @Override
    public boolean isPointerType() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'isPointerType'");
    }

    @Override
    public boolean isChar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'isChar'");
    }
}
