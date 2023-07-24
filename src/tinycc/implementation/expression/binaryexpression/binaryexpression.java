package tinycc.implementation.expression.binaryexpression;

import tinycc.diagnostic.Diagnostic;
import tinycc.implementation.expression.Expression;
import tinycc.implementation.type.Type;
import tinycc.parser.Token;
import tinycc.parser.TokenKind;

public class binaryexpression extends Expression{
    private Expression leftOperand;
    private Expression rightOperand;
    private Token operator;
//just follows syntax in pdf
    public binaryexpression(Expression leftExpression, Expression rightExpression, Token operator) {
        this.leftOperand = leftExpression;
        this.rightOperand = rightExpression;
        this.operator = operator;
    }

    public Expression getLeftOperand() {
        return leftOperand;
    }

    public Expression getRightOperand() {
        return rightOperand;
    }

    public Token getOperator() {
        return operator;
    }
//syntax from pdf
//Binary operations are printed as Binary_op[left, right]. Note that in TinyC, assignments are treated
//as binary expression statements, so they follow this syntax as well. Binary_ +[ Const_2 , Var_x ] Binary_ =[ Var_y , Const_0 ]
    @Override
    public String toString() {
        return "Binary_" + operator.toString() + "[" + leftOperand.toString() + "," + rightOperand.toString() + "]";
    }

    @Override
    public Type gettype(Diagnostic diagnostic) 
    {
        if(operator.getKind() == TokenKind.SLASH)
        {
            return new divormulexpression(leftOperand, rightOperand, operator).gettype(diagnostic);
        }
        else if(operator.getKind() == TokenKind.PLUS)
        {
            return new addexpression(leftOperand, rightOperand, operator).gettype(diagnostic);
        }
        else if(operator.getKind() == TokenKind.MINUS){
            return new subexpression(leftOperand, rightOperand, operator).gettype(diagnostic);
        }
        else if (operator.getKind() == TokenKind.EQUAL_EQUAL){
            return new equalnotequalexpression(leftOperand, rightOperand, operator).gettype(diagnostic);
        }
        else if(operator.getKind()== TokenKind.BANG_EQUAL){
            return new equalnotequalexpression(leftOperand, rightOperand, operator).gettype(diagnostic);
        }
        else if(operator.getKind()== TokenKind.GREATER_EQUAL){
            return new allgreaterthanlessthan(leftOperand, rightOperand, operator).gettype(diagnostic);
        
            } else if(operator.getKind()== TokenKind.LESS_EQUAL){
            
            return new allgreaterthanlessthan(leftOperand, rightOperand, operator).gettype(diagnostic);

            }  else if(operator.getKind()== TokenKind.GREATER){
            
            return new allgreaterthanlessthan(leftOperand, rightOperand, operator).gettype(diagnostic);
            }

            else if(operator.getKind()== TokenKind.LESS){
            
            return new allgreaterthanlessthan(leftOperand, rightOperand, operator).gettype(diagnostic);
            
        }else if(operator.getKind()== TokenKind.EQUAL){
            
            return new assignexpression(leftOperand, rightOperand, operator).gettype(diagnostic);
            
        }else if(operator.getKind()== TokenKind.ASTERISK){
            
            return new divormulexpression(leftOperand, rightOperand, operator).gettype(diagnostic);
            
        }
        else {
            diagnostic.printError(operator, "Something else has been passed instead of void");
            return null;
        }
    }



    
}
