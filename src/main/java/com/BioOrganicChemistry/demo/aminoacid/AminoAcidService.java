package com.BioOrganicChemistry.demo.aminoacid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AminoAcidService {

    private final AminoAcidRepository aminoAcidRepository;

    @Autowired
    public AminoAcidService(AminoAcidRepository aminoAcidRepository) {
        this.aminoAcidRepository = aminoAcidRepository;
    }

    public List<AminoAcid> getAminoAcids() {
        return aminoAcidRepository.findAll();
    }

    public void addNewAminoAcid(AminoAcid aminoAcid) {
        System.out.println(aminoAcid);
    }
}
