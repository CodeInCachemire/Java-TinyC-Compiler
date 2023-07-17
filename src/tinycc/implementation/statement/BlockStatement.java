package tinycc.implementation.statement;

import java.util.List;

import tinycc.diagnostic.Locatable;

public class BlockStatement extends Statement {
    private List<Statement> statements;
    private Locatable location;

    public BlockStatement(Locatable location, List<Statement> statements) {
        this.location = location;
        this.statements = statements;
    }

    public List<Statement> getStatements() {
        return statements;
    }

    public Locatable getLocation() {
        return location;
    }

    @Override
    public String toString() {
        String result = "Block [ ";
        for (int i = 0; i < statements.size(); i++) {
            result += statements.get(i).toString();
            if (i < statements.size() - 1) {
                result += " , ";
            }
        }
        result += " ]";
        return result;
    }
}
