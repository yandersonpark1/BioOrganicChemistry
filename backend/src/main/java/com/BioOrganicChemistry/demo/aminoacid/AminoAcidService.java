package com.BioOrganicChemistry.demo.aminoacid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
public class AminoAcidService {

    private final AminoAcidRepository aminoAcidRepository;
    private final Random random = new Random();

    @Autowired
    public AminoAcidService(AminoAcidRepository aminoAcidRepository) {
        this.aminoAcidRepository = aminoAcidRepository;
    }

    public AminoAcid getAminoAcid(Long id) {
        return aminoAcidRepository.findById(id).orElseThrow(()-> new IllegalStateException("Amino Acid Not found"));
    }

    public AminoAcid getRandomAminoAcid() {

        List<AminoAcid> aminoAcids = aminoAcidRepository.findAll();
        if (aminoAcids.isEmpty()) {
            throw new IllegalStateException("No amino acids in database");
        }
        else {
            int randomInt = random.nextInt(aminoAcids.size());
            return aminoAcids.get(randomInt);
        }
    }

//    public void addNewAminoAcid(AminoAcid aminoAcid) {
//        System.out.println(aminoAcid);
//    }
}
