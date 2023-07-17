package tinycc.implementation.statement;

import tinycc.diagnostic.Locatable;
import tinycc.implementation.expression.Expression;

public class IfStatement extends Statement {
    private final Locatable loc;
    private final Expression condition;
    private final Statement consequence;
    private final Statement alternative;

    public IfStatement(Locatable loc, Expression condition, Statement consequence, Statement alternative) {
        this.loc = loc;
        this.condition = condition;
        this.consequence = consequence;
        this.alternative = alternative;
    }

    public Locatable getLoc() {
        return loc;
    }

    public Expression getCondition() {
        return condition;
    }

    public Statement getConsequence() {
        return consequence;
    }

    public Statement getAlternative() {
        return alternative;
    }

    @Override
    public String toString() {
        String result = "If[" + condition.toString() + ", " + consequence.toString();
        if (alternative != null) {
            result += ", " + alternative.toString();
        }
        result += "]";
        return result;
    }
}
