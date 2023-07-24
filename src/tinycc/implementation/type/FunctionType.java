package tinycc.implementation.type;

import java.util.List;

public class FunctionType extends Type {
    private Type returnTipe;
    private List<Type> parameters;

    public FunctionType(Type returnType, List<Type> parameters) {
        this.returnTipe = returnType;
        this.parameters = parameters;
    }

    public Type getReturnType() {
        return returnTipe;
    }
    
    @Override
    public List<Type> getParameters() {
        return parameters;
    }

    @Override
    public String toString() {
        String string = "FunctionType[";
        string += returnTipe.toString();
        for (int i = 0; i < parameters.size(); i++) {
            string += ", " + parameters.get(i).toString();
        }
        string += "]";
        return string;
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
        return false;
    }

    @Override
    public boolean isIdenticalTo(Type otherType) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'isIdenticalTo'");
    }
    
    
}
