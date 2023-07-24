package tinycc.implementation.expression.unaryexpression;

import tinycc.diagnostic.Diagnostic;
import tinycc.diagnostic.Locatable;
import tinycc.implementation.expression.Expression;
import tinycc.implementation.expression.PrimaryExpression.CharacterConstant;
import tinycc.implementation.expression.PrimaryExpression.IntConstant;
import tinycc.implementation.expression.PrimaryExpression.StringLiteral;
import tinycc.parser.Token;

public class SizeOf extends UnaryExpression {
    Diagnostic diagnostic; //you need to get diagnosed bro, you are retarded ;)
    Locatable location; //laugh if you want to recieve the code
    public SizeOf(Token operator, boolean postfix, Expression operand) {
        super(operator, postfix, operand);
    }


    /*public int evaluateSize(Expression operand) {
        if (operand instanceof StringLiteral) {
            // For string literals, return the length of the string including the null terminator
            return operand.toString().length() + 1;
        } else if (operand instanceof IntConstant) {
            // For integer types, return 4 bytes
            return 4;
        } else if (operand instanceof CharacterConstant) {
            // For character types, return 1 byte
            return 1;
        } else {
           diagnostic.printError(location,"bro stopp taking pics ");
        }
        return 0;
    }*/
}
