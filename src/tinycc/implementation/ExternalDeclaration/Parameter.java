package tinycc.implementation.ExternalDeclaration;

import tinycc.implementation.type.Type;
import tinycc.parser.Token;

// Class representing the Parameter
public class Parameter {
    private Type type;
    private Token identifier;

    public Parameter(Type type, Token identifier) {
        this.type = type;
        this.identifier = identifier;
    }

    // Getters for type and identifier
    public Type getType() {
        return type;
    }

    public Token getIdentifier() {
        return identifier;
    }
}