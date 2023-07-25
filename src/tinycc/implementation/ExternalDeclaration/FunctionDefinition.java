package tinycc.implementation.ExternalDeclaration;

import java.util.List;

import tinycc.implementation.statement.Statement;
import tinycc.implementation.type.Type;
import tinycc.parser.Token;
import tinycc.parser.TokenKind;
import tinycc.diagnostic.Diagnostic;

// Inner class for representing a function
public class FunctionDefinition extends Statement {
    private Type returnType;
    private Token identifier;
    private List<Token> namedParameters;
    private Statement block;

    public FunctionDefinition(Type returnType, Token name, List<Token> parameterNames, Statement block) {
        this.returnType = returnType;
        this.identifier = name;
        this.namedParameters = parameterNames;
        this.block = block;
        
    }

    // Getters for returnType, identifier, namedParameters, and block
    public Type getReturnType() {
        return returnType;
    }

    public Token getIdentifier() {
        return identifier;
    }

    public List<Token> getNamedParameters() {
        return namedParameters;
    }

    public Statement getBlock() {
        return block;
    }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(returnType.toString()).append(" ")
                .append(identifier.toString()).append("(");
        if (namedParameters != null && !namedParameters.isEmpty()) {
            for (int i = 0; i < namedParameters.size(); i++) {
                sb.append(namedParameters.get(i).toString());
                if (i < namedParameters.size() - 1) {
                    sb.append(", ");
                }
            }
        }
        sb.append(") ");
        sb.append(block.toString());
        return sb.toString();
    }

    private void checkFunctionParametersType(Diagnostic diagnostic) {
        for (Token parameterName : namedParameters) {
            if (parameterName.getKind() == TokenKind.VOID) {
                diagnostic.printError(parameterName, "Function parameters cannot be of type void.");
            }
        }
    }
}