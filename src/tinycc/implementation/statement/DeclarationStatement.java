package tinycc.implementation.statement;

import tinycc.implementation.expression.Expression;
import tinycc.implementation.type.Type;
import tinycc.parser.Token;

public class DeclarationStatement extends Statement {
    private Type type;
    private Token name;
    private Expression init;

    public DeclarationStatement(Type type, Token name, Expression expression) {
        this.type = type;
        this.name = name;
        this.init = expression;
    }

    public Type getType() {
        return type;
    }

    public Token getName() {
        return name;
    }

    public Expression getInit() {
        return init;
    }

    @Override
    public String toString() {
        if (init != null) {
            return "Declaration_" + name.getText() + " [ " + type.toString() + " , " + init.toString() + " ]";
        } else {
            return "Declaration_" + name.getText() + " [ " + type.toString() + " ]";
        }
    }
}
