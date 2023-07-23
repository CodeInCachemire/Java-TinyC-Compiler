package tinycc.implementation.type;

import tinycc.diagnostic.Diagnostic;
import tinycc.diagnostic.Locatable;

public class PointerType extends ScalarType{

    private Type typebase;
    private Locatable location;
    Diagnostic diagnostic;

    public PointerType(Type chickennuggets)
    {   
        if(chickennuggets instanceof FunctionType)
        {
            diagnostic.printError(location, "Something else has been passed instead of void");
        }
        this.typebase=chickennuggets;
    }

    public Type gettypeBasType(){
        return typebase;
      }

    @Override
    public String toString() {
        return "Pointer[" + typebase.toString()+"]";
    }
    
}
