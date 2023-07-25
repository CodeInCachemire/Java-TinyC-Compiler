package tinycc.implementation.ExternalDeclaration;

import java.util.List;

// Class representing the NamedParameterList
public class NamedParameterList {
    private List<NamedParameter> namedParameters;

    public NamedParameterList(List<NamedParameter> namedParameters) {
        this.namedParameters = namedParameters;
    }

    // Getter for namedParameters
    public List<NamedParameter> getNamedParameters() {
        return namedParameters;
    }
}