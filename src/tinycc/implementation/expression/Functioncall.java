package tinycc.implementation.expression;

import java.util.List;

import tinycc.diagnostic.Diagnostic;
import tinycc.implementation.type.Type;
import tinycc.parser.Token;

public class Functioncall extends Expression {

    private Expression callee;
    private List<Expression> arguments;
    private Token token;

    public Functioncall(Token token, Expression callee, List<Expression> arguments) {
        this.callee = callee;
        this.arguments = arguments;
        this.token=token;
    }

    public Expression getCallee() {
        return callee;
    }

    public List<Expression> getArguments() {
        return arguments;
    }

    public Token getToken() {
        return token;
    }

    @Override
    public String toString() {
        String result = "Call[" + callee.toString();
        if (!arguments.isEmpty()) {
            result += ", ";
            for (int i = 0; i < arguments.size(); i++) {
                result += arguments.get(i).toString();
                if (i < arguments.size() - 1) {
                    result += ", ";
                }
            }
        }
        result += "]";
        return result;
    }

    @Override
    public Type checkType(Diagnostic diagnostic) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'checkType'");
    }


    
}
