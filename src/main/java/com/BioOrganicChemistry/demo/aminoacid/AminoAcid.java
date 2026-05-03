package com.BioOrganicChemistry.demo.aminoacid;


import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.*;

@Entity
@Table
public class AminoAcid {
    @Id
    @SequenceGenerator(
            name = "aminoacid_sequence",
            sequenceName = "aminoacid_sequence",
            allocationSize = 1
    )

    @GeneratedValue (
            strategy = GenerationType.SEQUENCE,
            generator = "aminoacid_sequence"
    )

    private Long id;

    private String name;

    private String oneLetterCode;

    private String threeLetterCode;

    private String property;

    private String imagePath;

    public AminoAcid() {

    }

    public AminoAcid(
                     Long id,
                     String name,
                     String oneLetterCode,
                     String threeLetterCode,
                     String property,
                     String imagePath) {
        this.property = property;
        this.id = id;
        this.name = name;
        this.oneLetterCode = oneLetterCode;
        this.threeLetterCode = threeLetterCode;
        this.imagePath = imagePath;
    }

    public AminoAcid(String name,
                     String oneLetterCode,
                     String threeLetterCode,
                     String property,
                     String imagePath) {
        this.name = name;
        this.oneLetterCode = oneLetterCode;
        this.threeLetterCode = threeLetterCode;
        this.property = property;
        this.imagePath = imagePath;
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

    public String getOneLetterCode() {
        return oneLetterCode;
    }

    public void setOneLetterCode(String oneLetterCode) {
        this.oneLetterCode = oneLetterCode;
    }

    public String getThreeLetterCode() {
        return this.threeLetterCode;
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

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    @Override
    public String toString() {
        return "AminoAcid{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", OneLetterCode=" + oneLetterCode + '\'' +
                ", ThreeLetterCode=" + threeLetterCode + '\'' +
                ", property='" + property + '\'' +
                ", imagePath='" + imagePath + '\'' +
                '}';
    }
}
