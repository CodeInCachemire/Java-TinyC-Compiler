package tinycc.implementation.expression.PrimaryExpression;

import tinycc.parser.Token;

public class CharacterConstant extends PrimaryExpression {

    private Token value;
    
    public CharacterConstant(Token token) {
        this.value = token;
    }
    public Token getToken() {
        return value;
    }


    @Override
    public String toString() {
        return "Const_" + value.toString();
    }

    //Integer constants, character constants and string literals are printed as Const_c. Character constants and string literals are printed including their respective quotes.
}
