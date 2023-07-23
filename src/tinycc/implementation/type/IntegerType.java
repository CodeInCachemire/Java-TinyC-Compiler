package tinycc.implementation.type;



import tinycc.diagnostic.Diagnostic;
import tinycc.diagnostic.Locatable;
import tinycc.parser.TokenKind;

/**
 * Represents the void type in TinyC.
 */
public class IntegerType extends ScalarType {

    private TokenKind kind;
    Diagnostic diagnostic;
    Locatable location;

    public IntegerType(TokenKind hippityhoppity)
    {
        if(hippityhoppity!=TokenKind.INT && hippityhoppity!=TokenKind.CHAR )
        {
            diagnostic.printError(location, "Something else has been passed instead of char/int");
        }
        this.kind=hippityhoppity;
    }

    public TokenKind getthetypename(){
        return kind;
    }

    

    @Override
    public String toString() {
        return (kind == TokenKind.CHAR) ? "Char_" : "Int_";
    }
}