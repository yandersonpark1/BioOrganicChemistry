package com.BioOrganicChemistry.demo.aminoacid;

public class AminoAcid {
    private Long id;

    private String name;

    private char OneLetterCode;

    private String ThreeLetterCode;

    private String property;

    public AminoAcid(
                     Long id,
                     String name,
                     char oneLetterCode,
                     String threeLetterCode,
                     String property) {
        this.property = property;
        this.id = id;
        this.name = name;
        OneLetterCode = oneLetterCode;
        this.ThreeLetterCode = threeLetterCode;
    }

    public AminoAcid(String name,
                     char oneLetterCode,
                     String threeLetterCode,
                     String property) {
        this.name = name;
        OneLetterCode = oneLetterCode;
        this.ThreeLetterCode = threeLetterCode;
        this.property = property;
    }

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
        return OneLetterCode;
    }

    public void setOneLetterCode(char oneLetterCode) {
        OneLetterCode = oneLetterCode;
    }

    public String getThreeLetterCode() {
        return this.ThreeLetterCode;
    }

    public void setThreeLetterCode(String threeLetterCode) {
        this.ThreeLetterCode = threeLetterCode;
    }

    public String getProperty() {
        return property;
    }

    public void setProperty(String property) {
        this.property = property;
    }

    @Override
    public String toString() {
        return "AminoAcid{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", OneLetterCode=" + OneLetterCode +
                ", ThreeLetterCode=" + ThreeLetterCode + '\'' +
                ", property='" + property + '\'' +
                '}';
    }
}
