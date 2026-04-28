package com.BioOrganicChemistry.demo.aminoacid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "api/v1/aminoacid")
public class AminoAcidController {

    final AminoAcidService aminoAcidService;

    @Autowired
    public AminoAcidController(AminoAcidService aminoAcidService) {

        this.aminoAcidService = aminoAcidService;
    }

    @GetMapping
    public List<AminoAcid> getAminoAcids() {

        return aminoAcidService.getAminoAcids();
    }

    @PostMapping
    public void registerNewAminoAcid(@RequestBody AminoAcid aminoacid) {
        aminoAcidService.addNewAminoAcid(aminoacid);
    }
}
