package tinycc.implementation.type;



import tinycc.diagnostic.Diagnostic;
import tinycc.diagnostic.Locatable;
import tinycc.parser.TokenKind;

/**
 * Represents the void type in TinyC.
 */
public class VoidType extends ObjectType {

    private TokenKind typename;
    Diagnostic diagnostic;
    Locatable location;

    public VoidType(TokenKind hippityhoppity)
    {
        if(hippityhoppity!=TokenKind.VOID)
        {
            diagnostic.printError(location, "Something else has been passed instead of void");
        }
        this.typename=hippityhoppity;
    }

    public TokenKind getthetypename(){
        return typename;
    }

    

    @Override
    public String toString() {
        return "Type_" +typename;
    }
}

