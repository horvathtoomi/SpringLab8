package hu.bme.aut.springdata.springdata_lab.controller.exception;

import java.util.ArrayList;
import java.util.List;

public class ErrorResponseDTO {

    private List<String> errors = new ArrayList<>();

    public ErrorResponseDTO(List<String> errors) {
        this.errors = errors;
    }

    public List<String> getErrors() {
        return errors;
    }
}