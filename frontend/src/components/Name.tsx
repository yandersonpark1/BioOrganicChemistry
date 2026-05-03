import { useState } from "react";

function Name() {
     
    const [answer, setAnswer] = useState("");
    
    return  (
    
        <div className="mb-3">
            <label className="form-label">Name</label>
            <input 
                type="text" 
                className="form-control" 
                value={answer} 
                placeholder="Alanine" 
                onChange={(e) => setAnswer(e.target.value)}
            />
        </div>

    ); 
}

export default Name;