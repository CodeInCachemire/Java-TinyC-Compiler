package tinycc.implementation.ExternalDeclaration;

import tinycc.implementation.type.Type;
import tinycc.parser.Token;

//class for representing a global variable
public class GlobalVariable extends ExternalDeclaration {
        private Type type;
        private Token identifier;

        public GlobalVariable(Type type, Token identifier) {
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

        @Override
        public String toString() {
            return type.toString() + " " + identifier.toString() + ";";
        }
}
