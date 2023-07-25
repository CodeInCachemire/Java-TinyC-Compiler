package tinycc.implementation.ExternalDeclaration;

import tinycc.implementation.type.Type;
import tinycc.parser.Token;

// Class representing the NamedParameter
public class NamedParameter {
    private Type type;
    private Token identifier;

    public NamedParameter(Type type, Token identifier) {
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