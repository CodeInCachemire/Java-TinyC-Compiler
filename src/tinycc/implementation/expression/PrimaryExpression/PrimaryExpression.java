package tinycc.implementation.expression.PrimaryExpression;

import tinycc.implementation.expression.Expression;

public abstract class PrimaryExpression extends Expression{
    /*private Token token;

    public PrimaryExpression(Token token) {
        this.token = token;
    }

    public Token getToken() {
        return token;
    }*/
    
    public abstract String toString();


    //Integer constants, character constants and string literals are printed as Const_c. Character constants and string literals are printed including their respective quotes.

    //Variables are printed as Var_name. For example, the variable abc_def is printed as:Var_abc_def

    //because variables use a different tostring, i made the class primary expression abstract, so the tostring method is also abstract then i wrote each file with constructors and necessary to string
}
