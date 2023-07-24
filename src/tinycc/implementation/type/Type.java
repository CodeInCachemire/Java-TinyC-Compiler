package tinycc.implementation.type;

import java.util.List;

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
	public abstract boolean isCompletetype();
	public abstract Type getPointerType();
	public abstract boolean isVoidPointer();
	public abstract boolean isIdenticalTo(Type otherType);
	public abstract List<Type> getParameters();

}



