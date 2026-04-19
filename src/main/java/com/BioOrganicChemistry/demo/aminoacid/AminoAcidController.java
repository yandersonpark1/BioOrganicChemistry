package com.BioOrganicChemistry.demo.aminoacid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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

}
