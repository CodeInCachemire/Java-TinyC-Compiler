package tinycc.implementation.type;

public class PointerType extends Type{

    private Type typebase;

    public PointerType(Type chickennuggets)
    {
        this.typebase=chickennuggets;
    }

    public Type getBaseType(){
        return typebase;
      }

    @Override
    public String toString() {
        return "Pointer[" + typebase.toString()+"]";
    }

    @Override
    public boolean isInt() {
        return false;
    }
    public boolean isPointerType() {
        return typebase instanceof PointerType;
    }

    @Override
    public boolean isChar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'isChar'");
    }

    @Override
    public boolean isLValue() {
        // A pointer type is an L-value only if its base type is an object type
        return typebase.isCompleteType();
    }

    
    
}
