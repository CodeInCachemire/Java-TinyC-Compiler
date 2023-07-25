package tinycc.implementation.statement;

import java.util.List;

import tinycc.implementation.type.Type;
import tinycc.parser.Token;
import tinycc.parser.TokenKind;
import tinycc.diagnostic.Diagnostic;

// Inner class for representing a function
public class FunctionDefinition extends Statement {
    private Type returnType;
    private Token name;
    private List<Token> parameterNames;
    private Statement body;

    public FunctionDefinition(Type returnType, Token name, List<Token> parameterNames, Statement body) {
        this.returnType = returnType;
        this.name = name;
        this.parameterNames = parameterNames;
        this.body = body;
        
    }

    public Type getfunctionType(){
        return returnType;
    }

    public Token getname(){
        return name;
    }

    public Statement getbody(){
        return body;
    }

    public List<Token> getparameters(){
        return parameterNames;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(returnType.toString()).append(" ")
                .append(name.toString()).append("(");
        if (parameterNames != null && !parameterNames.isEmpty()) {
            for (int i = 0; i < parameterNames.size(); i++) {
                sb.append(parameterNames.get(i).toString());
                if (i < parameterNames.size() - 1) {
                    sb.append(", ");
                }
            }
        }
        sb.append(") ");
        sb.append(body.toString());
        return sb.toString();
    }

    private void checkFunctionParametersType(Diagnostic diagnostic) {
        for (Token parameterName : parameterNames) {
            if (parameterName.getKind() == TokenKind.VOID) {
                diagnostic.printError(parameterName, "Function parameters cannot be of type void.");
            }
        }
    }
}