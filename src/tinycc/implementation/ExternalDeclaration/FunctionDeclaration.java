package tinycc.implementation.ExternalDeclaration;

import java.util.List;

import tinycc.implementation.type.Type;
import tinycc.parser.Token;

// Class representing the FunctionDeclaration
public class FunctionDeclaration extends ExternalDeclaration {
    private Type returnType;
    private Token identifier;
    private List<Parameter> parameters;

    public FunctionDeclaration(Type returnType, Token identifier, List<Parameter> parameters) {
        this.returnType = returnType;
        this.identifier = identifier;
        this.parameters = parameters;
    }

    // Getters for returnType, identifier, and parameters
    public Type getReturnType() {
        return returnType;
    }

    public Token getIdentifier() {
        return identifier;
    }

    public List<Parameter> getParameters() {
        return parameters;
    }
}