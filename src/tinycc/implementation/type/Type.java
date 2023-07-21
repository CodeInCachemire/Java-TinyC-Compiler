package tinycc.implementation.type;

/**
 * The main type class (see project description)
 *
 * You can change this class but the given name of the class must not be
 * modified.
 */
public abstract class Type {

	/**
	 * Creates a string representation of this type.
	 *
	 * @remarks See project documentation.
	 * @see StringBuilder
	 */
	@Override
	public abstract String toString();
	
	public abstract boolean isInt();
	public abstract boolean isPointerType();
	public abstract boolean isChar();
	

	public boolean isCompleteType() {
        return isChar() || isInt() || isPointerType();
    }

	public boolean isLValue() {
        // By default, most types are not L-values
        return false;
    }


}
