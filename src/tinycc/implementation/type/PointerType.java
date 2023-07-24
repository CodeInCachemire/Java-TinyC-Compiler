package tinycc.implementation.type;

import java.util.List;

public class PointerType extends ScalarType{

    private Type typebase;

    public PointerType(Type chickennuggets)
    {   
        this.typebase=chickennuggets;
    }

    public Type gettypeBasType(){
        return typebase;
      }

    @Override
    public String toString() {
        return "Pointer[" + typebase.toString()+"]";
    }
    @Override
    public boolean isCompletetype(){
        if(typebase instanceof ScalarType){
            return true;
        }
        return false;
    }
    
    @Override
    public Type getPointerType(){
        return typebase;
    }

    @Override
    public boolean isVoidPointer(){
        if(typebase instanceof VoidType)
            return true;
        return false;
    }

    @Override
    public boolean isIdenticalTo(Type otherType) {
        return this.typebase == otherType;
    }

    @Override
    public List<Type> getParameters() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getParameters'");
    }
    
    
}
