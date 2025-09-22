package com.academiadedesenvolvedores.project_street_wear.excetions.dto;

public class ExpectionResponseDTO {
    private String message;

    public ExpectionResponseDTO(String message){
        this.setMessage(message);
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
