package com.BioOrganicChemistry.demo.aminoacid;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class AminoAcidConfig {

    @Bean
    CommandLineRunner commandLineRunner(AminoAcidRepository repository) {
        return args -> {
            // checks that table is empty to keep idempotency
            if (repository.count() == 0) {

                // Actual Creation of 20 amino acids

                AminoAcid Alanine = new AminoAcid(
                        "Alanine",
                        "A",
                        "Ala",
                        "Nonpolar",
                        "/images/amino-acids/alanine.png"
                );

                AminoAcid Leucine = new AminoAcid(
                        "Leucine",
                        "L",
                        "Leu",
                        "Nonpolar",
                        "/images/amino-acids/leucine.png"
                );

                AminoAcid Valine = new AminoAcid(
                        "Valine",
                        "V",
                        "Val",
                        "Nonpolar",
                        "/images/amino-acids/valine.png"
                );

                AminoAcid Isoleucine = new AminoAcid(
                        "Isoleucine",
                        "I",
                        "Ile",
                        "Nonpolar",
                        "/images/amino-acids/isoleucine.png"
                );

                AminoAcid Methionine = new AminoAcid(
                        "Methionine",
                        "M",
                        "Met",
                        "Nonpolar",
                        "/images/amino-acids/methionine.png"
                );

                AminoAcid Phenylalanine = new AminoAcid(
                        "Phenylalanine",
                        "F",
                        "Phe",
                        "Nonpolar",
                        "/images/amino-acids/phenylalanine.png"
                );

                AminoAcid Tyrosine = new AminoAcid(
                        "Tyrosine",
                        "Y",
                        "Tyr",
                        "Nonpolar",
                        "/images/amino-acids/tyrosine.png"
                );

                AminoAcid Tryptophan = new AminoAcid(
                        "Tryptophan",
                        "W",
                        "Trp",
                        "Nonpolar",
                        "/images/amino-acids/tryptophan.png"
                );

                AminoAcid Serine = new AminoAcid(
                        "Serine",
                        "S",
                        "Ser",
                        "Polar uncharged",
                        "/images/amino-acids/serine.png"
                );

                AminoAcid Threonine = new AminoAcid(
                        "Threonine",
                        "T",
                        "Thr",
                        "Polar uncharged",
                        "/images/amino-acids/threonine.png"
                );

                AminoAcid Asparagine = new AminoAcid(
                        "Asparagine",
                        "N",
                        "Asn",
                        "Polar uncharged",
                        "/images/amino-acids/asparagine.png"
                );

                AminoAcid Glutamine = new AminoAcid(
                        "Glutamine",
                        "Q",
                        "Gln",
                        "Polar uncharged",
                        "/images/amino-acids/glutamine.png"
                );

                AminoAcid Arginine = new AminoAcid(
                        "Arginine",
                        "R",
                        "Arg",
                        "Polar Positive charged",
                        "/images/amino-acids/arginine.png"
                );

                AminoAcid Histidine = new AminoAcid(
                        "Histidine",
                        "H",
                        "His",
                        "Polar Positive charged",
                        "/images/amino-acids/histidine.png"
                );

                AminoAcid Lysine = new AminoAcid(
                        "Lysine",
                        "K",
                        "Lys",
                        "Polar Positive charged",
                        "/images/amino-acids/lysine.png"
                );

                AminoAcid Aspartate = new AminoAcid(
                        "Aspartate",
                        "D",
                        "Asp",
                        "Polar Negative charged",
                        "/images/amino-acids/aspartate.png"
                );

                AminoAcid Glutamate = new AminoAcid(
                        "Glutamate",
                        "E",
                        "Glu",
                        "Polar Negative charged",
                        "/images/amino-acids/glutamate.png"
                );

                AminoAcid Cysteine = new AminoAcid(
                        "Cysteine",
                        "C",
                        "Cys",
                        "Polar uncharged",
                        "/images/amino-acids/cysteine.png"
                );

                AminoAcid Proline = new AminoAcid(
                        "Proline",
                        "P",
                        "Pro",
                        "Nonpolar",
                        "/images/amino-acids/proline.png"
                );

                AminoAcid Glycine = new AminoAcid(
                        "Glycine",
                        "G",
                        "Gly",
                        "Nonpolar",
                        "/images/amino-acids/glycine.png"
                );

                

                repository.saveAll(
                        List.of(Alanine, Leucine, Valine, Isoleucine, Methionine,
                                Phenylalanine, Tyrosine, Tryptophan,
                                Serine, Threonine, Asparagine,
                                Glutamine, Arginine, Histidine, Lysine,
                                Aspartate, Glutamate, Cysteine, Proline, Glycine)
                );
            }

        };
    }
}
