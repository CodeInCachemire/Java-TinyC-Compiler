package tinycc.implementation.expression;

import java.util.List;

import prog2.tests.pub.ast.FunctionCallTests;
import tinycc.parser.Token;
import tinycc.parser.TokenKind;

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

/*   @Override
    public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("Call[");
    sb.append(callee.toString());
    if (!arguments.isEmpty()) {
        sb.append(", ");
        for (int i = 0; i < arguments.size(); i++) {
            sb.append(arguments.get(i).toString());
            if (i < arguments.size() - 1) {
                sb.append(", ");
            }
        }
    }
    sb.append("]");
    return sb.toString();

}*/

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


    
}
