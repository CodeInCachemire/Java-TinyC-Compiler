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

    public boolean isInt() {
        return false;
    }

    public boolean isPointerType() {
        return false;
    }

    public boolean isChar() {
        return false;
    }
    
    
}
