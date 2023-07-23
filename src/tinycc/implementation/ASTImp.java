package tinycc.implementation;

import java.util.ArrayList;
import java.util.List;

import tinycc.diagnostic.Locatable;
import tinycc.implementation.expression.Expression;
import tinycc.implementation.expression.Functioncall;
import tinycc.implementation.expression.PrimaryExpression.CharacterConstant;
import tinycc.implementation.expression.PrimaryExpression.Identifier;
import tinycc.implementation.expression.PrimaryExpression.IntConstant;
import tinycc.implementation.expression.PrimaryExpression.StringLiteral;
import tinycc.implementation.expression.binaryexpression.binaryexpression;
import tinycc.implementation.expression.unaryexpression.UnaryExpression;
import tinycc.implementation.statement.BlockStatement;
import tinycc.implementation.statement.DeclarationStatement;
import tinycc.implementation.statement.ExpressionStatement;
import tinycc.implementation.statement.IfStatement;
import tinycc.implementation.statement.ReturnStatement;
import tinycc.implementation.statement.Statement;
import tinycc.implementation.statement.WhileStatement;
import tinycc.implementation.type.FunctionType;
import tinycc.implementation.type.IntegerType;
import tinycc.implementation.type.PointerType;
import tinycc.implementation.type.Type;
import tinycc.implementation.type.VoidType;
import tinycc.parser.ASTFactory;
import tinycc.parser.Token;
import tinycc.parser.TokenKind;

public class ASTImp implements ASTFactory{

///// SIMPLY create new instances of the object
    @Override
    public Statement createBlockStatement(Locatable loc, List<Statement> statements) {
        return new BlockStatement(loc,statements);
    }

    @Override
    public Statement createDeclarationStatement(Type type, Token name, Expression init) {
        return new DeclarationStatement(type,name,init);
    }

    @Override
    public Statement createExpressionStatement(Locatable loc, Expression expression) {
        return new ExpressionStatement(expression, loc);
    }

    @Override
    public Statement createIfStatement(Locatable loc, Expression condition, Statement consequence,
            Statement alternative) {
        return new IfStatement(loc, condition, consequence, alternative);
    }

    @Override
    public Statement createReturnStatement(Locatable loc, Expression expression) {
        return new ReturnStatement(loc, expression);
    }

    @Override
    public Statement createWhileStatement(Locatable loc, Expression condition, Statement body) {
        return new WhileStatement(loc, condition, body);
    }

    @Override
    public Type createFunctionType(Type returnType, List<Type> parameters) {
        return new FunctionType(returnType, parameters);
    }

    @Override
    public Type createPointerType(Type pointsTo) {
        return new PointerType(pointsTo);
    }

    @Override
    public Type createBaseType(TokenKind kind) {
        if(kind==TokenKind.INT || kind==TokenKind.CHAR)
            return new IntegerType(kind);
        else if(kind==TokenKind.VOID){
            return new VoidType(kind);
        }else{
            throw new IllegalArgumentException("Non usable type", null);
        }
    }

    @Override
    public Expression createBinaryExpression(Token operator, Expression left, Expression right) {
        return new binaryexpression(left, right, operator);
    }

    @Override
    public Expression createCallExpression(Token token, Expression callee, List<Expression> arguments) {
       return new Functioncall(token, callee, arguments);
    }

    @Override
    public Expression createConditionalExpression(Token token, Expression condition, Expression consequence,
            Expression alternative) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'createConditionalExpression'");
    }

    @Override
    public Expression createUnaryExpression(Token operator, boolean postfix, Expression operand) {
        return new UnaryExpression(operator, postfix, operand);
    }

    @Override
    public Expression createPrimaryExpression(Token token) {
        //looking at the tokind file, we have just 4 types of primary expression tokens
        TokenKind kind = token.getKind();
            if (kind == TokenKind.CHARACTER)
                return new CharacterConstant(token);
            else if (kind == TokenKind.IDENTIFIER)
                return new Identifier(token);
            else if (kind == TokenKind.NUMBER)
                return new IntConstant(token);
            else if (kind == TokenKind.STRING)
                return new StringLiteral(token);
            else
                throw new IllegalArgumentException("Invalid token kind for primary expression: " + kind);
    }

    private List<Statement> translationUnit= new ArrayList<>();
    @Override
    public void createExternalDeclaration(Type type, Token name) {
        GlobalVariable globalVariable = new GlobalVariable(type, name);
        translationUnit.add(globalVariable);
    }

    @Override
    public void createFunctionDefinition(Type type, Token name, List<Token> parameterNames, Statement body) {
        // Handle the creation of functions
        Function function = new Function(type, name, parameterNames, body);
        
        translationUnit.add(function);
    }

    //class for representing a global variable
    private class GlobalVariable extends Statement {
        private Type type;
        private Token name;

        public GlobalVariable(Type type, Token name) {
            this.type = type;
            this.name = name;
        }

        @Override
        public String toString() {
            return type.toString() + " " + name.toString() + ";";
        }
    }

    // Inner class for representing a function
    private class Function extends Statement {
        private Type returnType;
        private Token name;
        private List<Token> parameterNames;
        private Statement body;

        public Function(Type returnType, Token name, List<Token> parameterNames, Statement body) {
            this.returnType = returnType;
            this.name = name;
            this.parameterNames = parameterNames;
            this.body = body;
        }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(returnType.toString()).append(" ")
                    .append(name.toString()).append("(");
            if (parameterNames != null && !parameterNames.isEmpty()) {
                for (int i = 0; i < parameterNames.size(); i++) {
                    sb.append(parameterNames.get(i).toString());
                    if (i < parameterNames.size() - 1) {
                        sb.append(", ");
                    }
                }
            }
            sb.append(") ");
            sb.append(body.toString());
            return sb.toString();
        }
    }
    
}
