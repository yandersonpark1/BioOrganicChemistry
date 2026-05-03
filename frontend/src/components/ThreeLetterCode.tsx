import { useState } from "react";

function ThreeLetterCode() {
    const [answer, setAnswer] = useState("");
    
    return (
        <div className="mb-3">
            <label className="form-label">Three Letter Code</label>
            <input 
                type="text" 
                className="form-control"
                value = {answer}  
                onChange ={(e) => setAnswer(e.target.value)}
                id="exampleFormControlInput1" 
                placeholder="Ala"> 
            </input>
        </div>
    )
}

export default ThreeLetterCode;