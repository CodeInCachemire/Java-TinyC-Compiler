package tinycc.implementation.statement;

import tinycc.diagnostic.Diagnostic;
import tinycc.diagnostic.Locatable;
import tinycc.implementation.expression.Expression;
import tinycc.implementation.type.Type;

public class ReturnStatement extends Statement {
    private final Locatable loc;
    private final Expression expression;

    public ReturnStatement(Locatable loc, Expression expression) {
        this.loc = loc;
        this.expression = expression;
    }

    public Locatable getLoc() {
        return loc;
    }

    public Expression getExpression() {
        return expression;
    }

    @Override
    public String toString() {
        if (expression != null) {
            return "Return[" + expression.toString() + "]";
        } else {
            return "Return[]";
        }
    }



    
    public Type gettype(Diagnostic diagnostic, FunctionDefinition functionDefinition) {
        // Get the return type of the enclosing function directly from the provided FunctionDefinition
        Type enclosingFunctionReturnType = functionDefinition.getfunctionType();

        // Check if the function has a return expression (if the return type is not void)
        if (enclosingFunctionReturnType.isCompletetype() && expression == null) {
            diagnostic.printError(loc, "Return statement requires an expression for non-void function");
            return null;
        }

        if (expression != null) {
            Type returnType = expression.gettype(diagnostic);
            if (returnType != null && !(enclosingFunctionReturnType.isIdenticalTo(returnType))) {
                diagnostic.printError(loc,"Return type mismatch. Expected: " + enclosingFunctionReturnType.toString() + ", Found: " + returnType.toString());
                return null;
            }
        }
        
        return enclosingFunctionReturnType;
    }
 
}
