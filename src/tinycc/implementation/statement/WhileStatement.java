package tinycc.implementation.statement;

import tinycc.diagnostic.Locatable;
import tinycc.implementation.expression.Expression;

public class WhileStatement extends Statement {
    private final Locatable loc;
    private final Expression condition;
    private final Statement body;

    public WhileStatement(Locatable loc, Expression condition, Statement body) {
        this.loc = loc;
        this.condition = condition;
        this.body = body;
    }

    public Locatable getLoc() {
        return loc;
    }

    public Expression getCondition() {
        return condition;
    }

    public Statement getBody() {
        return body;
    }

    @Override
    public String toString() {
        return "While[" + condition.toString() + ", " + body.toString() + "]";
    }
}
