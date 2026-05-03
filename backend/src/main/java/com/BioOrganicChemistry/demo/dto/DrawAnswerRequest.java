package com.BioOrganicChemistry.demo.dto;

// DTO for Drawing AminoAcid Game
// DTO matches JSON Key to variable name
public class DrawAnswerRequest {

    private Long id;
    private String name;
    private String oneLetterCode;
    private String threeLetterCode;
    private String property;

    public DrawAnswerRequest() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getOneLetterCode() {
        return oneLetterCode;
    }

    public void setOneLetterCode(String oneLetterCode) {
        this.oneLetterCode = oneLetterCode;
    }

    public String getThreeLetterCode() {
        return threeLetterCode;
    }

    public void setThreeLetterCode(String threeLetterCode) {
        this.threeLetterCode = threeLetterCode;
    }

    public String getProperty() {
        return property;
    }

    public void setProperty(String property) {
        this.property = property;
    }
}

