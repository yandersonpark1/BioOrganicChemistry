package com.BioOrganicChemistry.demo.aminoacid;

import com.BioOrganicChemistry.demo.dto.DrawAnswerRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;


@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping(path = "api/amino-acids")
public class AminoAcidController {

    private final AminoAcidService aminoAcidService;

    @Autowired
    public AminoAcidController(AminoAcidService aminoAcidService) {
        this.aminoAcidService = aminoAcidService;
    }

    @GetMapping("/random/draw")
    public Map<String, Object> getAminoAcids() {
            AminoAcid aminoAcid = aminoAcidService.getRandomAminoAcid();

            return Map.of(
                    "id", aminoAcid.getId(),
                    "name", aminoAcid.getName()
            );
    }

    @PostMapping("/draw/submit")
    // input should be an amino acid and gets id to get data from database
    public Map<String, Object> showCorrectAnswer(@RequestBody DrawAnswerRequest answers) {

        // these values are the same from the get method and helps identify amino acid from database
        // should be correct always
        Long id = answers.getId();
        String name = answers.getName();

        // User inputs and would need to be checked
        String answerOneLetterCode = answers.getOneLetterCode().toLowerCase().trim(); 
        String answerThreeLetterCode = answers.getThreeLetterCode().toLowerCase().trim(); 
        String answerProperty =  answers.getProperty().toLowerCase().trim(); 


        //Amino Acid from database
        AminoAcid aminoAcidAnswer = aminoAcidService.getAminoAcid(id);

        // correct Amino Acid Attributes
        String correctOneLetterCode = aminoAcidAnswer.getOneLetterCode().toLowerCase().trim();
        String correctThreeLetterCode = aminoAcidAnswer.getThreeLetterCode().toLowerCase().trim();
        String correctProperty =  aminoAcidAnswer.getProperty().toLowerCase().trim();
        String correctImagePath =  aminoAcidAnswer.getImagePath();

        //logic to check if answers are correct; return true if correct or else false
        Boolean isCorrectOneLetterCode = ( correctOneLetterCode.equals(answerOneLetterCode) );
        Boolean isCorrectThreeLetterCode = ( correctThreeLetterCode.equals(answerThreeLetterCode) );
        Boolean isCorrectProperty = ( correctProperty.equals(answerProperty) );

        return Map.of(
                "id", id,
                "name", name,
                "isOneLetterCode", isCorrectOneLetterCode,
                "isThreeLetterCode", isCorrectThreeLetterCode,
                "isCorrectProperty", isCorrectProperty,
                "imagePath", correctImagePath, 
                "oneLetterCode", correctOneLetterCode,
                "threeLetterCode", correctThreeLetterCode,
                "property", correctProperty
        );
    }

}
