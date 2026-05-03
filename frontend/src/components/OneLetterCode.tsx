import { useState } from "react";

function OneLetterCode() {
    const [answer, setAnswer] = useState("");
    
    return (
        <div className="mb-3">
            <label className="form-label">One Letter Code</label>
            <input 
                type="text" 
                className="form-control"
                value = {answer}  
                onChange ={(e) => setAnswer(e.target.value)}
                id="exampleFormControlInput1" 
                placeholder="A"> 
            </input>
        </div>
    )
}

export default OneLetterCode;