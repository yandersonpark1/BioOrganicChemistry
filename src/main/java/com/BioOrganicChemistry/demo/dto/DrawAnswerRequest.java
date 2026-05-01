package com.BioOrganicChemistry.demo.dto;

//dto for  Drawing AminoAcid Game
public class DrawAnswerRequest {

    private Long id;
    private String name;
    private char oneLetterCode;
    private String threeLetterCode;
    private String property;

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

    public char getOneLetterCode() {
        return oneLetterCode;
    }

    public void setOneLetterCode(char oneLetterCode) {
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

