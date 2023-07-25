package tinycc.implementation.scope;

import java.util.HashMap;
import java.util.Map;

import tinycc.implementation.ExternalDeclaration.GlobalVariable;
import tinycc.implementation.statement.FunctionDefinition;

public class Scope {
    private Scope parentScope; // Reference to the parent scope (if any)
    private Map<String, GlobalVariable> globalVariables; // Map to store global variables
    private Map<String, FunctionDefinition> functions; // Map to store functions

    public Scope(Scope parentScope) {
        this.parentScope = parentScope;
        this.globalVariables = new HashMap<>();
        this.functions = new HashMap<>();
    }

    public boolean addGlobalVariable(GlobalVariable variable) {
        String variableName = variable.toString();
        if (globalVariables.containsKey(variableName)) {
            return false; // Variable redeclaration in the same scope
        } else {
            globalVariables.put(variableName, variable);
            return true;
        }
    }

    public boolean addFunction(FunctionDefinition function) {
        String functionName = function.toString();
        if (functions.containsKey(functionName)) {
            return false; // Function redeclaration in the same scope
        } else {
            functions.put(functionName, function);
            return true;
        }
    }

    public GlobalVariable getGlobalVariable(String name) {
        return globalVariables.get(name);
    }

    public FunctionDefinition getFunction(String name) {
        return functions.get(name);
    }
}
