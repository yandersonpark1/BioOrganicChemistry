package com.BioOrganicChemistry.demo.aminoacid;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AminoAcidService {

    public List<AminoAcid> getAminoAcids() {
        return List.of(
                new AminoAcid(
                        1L,
                        "Alanine",
                        'A',
                        "Ala",
                        "Aliphatic"
                )
        );
    }
}
