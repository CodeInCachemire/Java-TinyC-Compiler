package tinycc.implementation.expression;

import java.util.List;

import tinycc.diagnostic.Diagnostic;
import tinycc.implementation.type.FunctionType;
import tinycc.implementation.type.Type;
import tinycc.parser.Token;

public class Functioncall extends Expression {

    private Expression callee;
    private List<Expression> arguments;
    private Token token;

    public Functioncall(Token token, Expression callee, List<Expression> arguments) {
        this.callee = callee;
        this.arguments = arguments;
        this.token = token;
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
    public Type gettype(Diagnostic diagnostic) {
        // Get the type of the function being called (callee)
        Type calleeType = callee.gettype(diagnostic);

        // Ensure that the callee is of function type
        if (!(calleeType instanceof FunctionType)) {
            diagnostic.printError(token, "Calling a non-function expression.");
            return null;
        }

        // Get the parameter types of the function
        List<Type> parameterTypes = ((FunctionType) calleeType).getParameters();

        // Check if the number of arguments matches the number of parameters
        if (arguments.size() != parameterTypes.size()) {
            diagnostic.printError(token, "Incorrect number of arguments for function call.");
            return null;
        }

        // Check if each argument is assignable to the corresponding parameter
        for (int i = 0; i < arguments.size(); i++) {
            Type argumentType = arguments.get(i).gettype(diagnostic);
            Type parameterType = parameterTypes.get(i);
            if (!parameterType.isIdenticalTo(argumentType)) {
                diagnostic.printError(token, "Argument type mismatch at position " + (i + 1) + ".");
                return null;
            }
        }

        // Return the return type of the function
        return ((FunctionType) calleeType).getReturnType();
    }
}
