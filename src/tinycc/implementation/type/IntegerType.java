package tinycc.implementation.type;

import java.util.List;

import tinycc.parser.TokenKind;

/**
 * Represents the void type in TinyC.
 */
public class IntegerType extends ScalarType {

    private TokenKind kind;

    public IntegerType(TokenKind hippityhoppity)
    {
        this.kind=hippityhoppity;
    }

    public TokenKind getKind(){
        return kind;
    }

    @Override
    public String toString() {
        return (kind == TokenKind.CHAR) ? "Type_char" : "Type_int";
    }

    @Override
    public boolean isCompletetype() {
        return true;
    }

    @Override
    public Type getPointerType() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getPointerType'");
    }

    @Override
    public boolean isVoidPointer() {
        return false;
    }

    @Override
    public boolean isIdenticalTo(Type otherType) {
        // IntegerType is identical to itself, not to other types
        return this== otherType;
    }

    @Override
    public List<Type> getParameters() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getParameters'");
    }

}