import { useState } from "react";

function Property() {
     
    const [answer, setAnswer] = useState("");
    
    return  (
    
        <div className="mb-3">
            <label className="form-label">Property</label>
            <input 
                type="text" 
                className="form-control" 
                value={answer} 
                placeholder="Polar" 
                onChange={(e) => setAnswer(e.target.value)}
            />
        </div>

    ); 
}

export default Property;