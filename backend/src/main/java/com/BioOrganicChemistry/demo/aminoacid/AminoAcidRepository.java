package com.BioOrganicChemistry.demo.aminoacid;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AminoAcidRepository
        extends JpaRepository<AminoAcid, Long> {
}
