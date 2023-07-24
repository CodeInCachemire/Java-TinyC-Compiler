package tinycc.implementation.type;



import java.util.List;

import tinycc.diagnostic.Diagnostic;
import tinycc.diagnostic.Locatable;
import tinycc.parser.TokenKind;

/**
 * Represents the void type in TinyC.
 */
public class VoidType extends ObjectType {

    private TokenKind typename;

    public VoidType(TokenKind hippityhoppity)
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
    public boolean isCompletetype() {
        return false;
    }

    @Override
    public Type getPointerType() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getPointerType'");
    }

    @Override
    public boolean isVoidPointer() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'isVoidPointer'");
    }

    @Override
    public boolean isIdenticalTo(Type otherType) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'isIdenticalTo'");
    }

    @Override
    public List<Type> getParameters() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getParameters'");
    }
}

