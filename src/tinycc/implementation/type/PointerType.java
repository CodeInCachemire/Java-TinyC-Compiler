package tinycc.implementation.type;

public class PointerType extends Type{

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
    
}
