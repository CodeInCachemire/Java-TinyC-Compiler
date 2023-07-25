package tinycc.implementation.ExternalDeclaration;

import java.util.List;

// Class representing the ParameterList
public class ParameterList {
    private List<Parameter> parameters;

    public ParameterList(List<Parameter> parameters) {
        this.parameters = parameters;
    }

    // Getter for parameters
    public List<Parameter> getParameters() {
        return parameters;
    }
}