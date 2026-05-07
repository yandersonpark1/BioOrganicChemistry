import Header from "./components/Header";

import Name from "./components/Name";
import Property from "./components/Property"; 
import OneLetterCode from "./components/OneLetterCode";
import ThreeLetterCode from "./components/ThreeLetterCode";
import Whiteboard from "./components/Whiteboard";
import { useState } from "react";

function App() {
  const [name, setName] = useState(""); 
  const [id, setId] = useState<number | null>(null);
  const [property, setProperty] = useState("");
  const [oneLetter, setOneLetter] = useState("");
  const [threeLetter, setThreeLetter] = useState("");
  const [result, setResult] = useState<any>(null);
  const [whiteboardClear, setWhiteboardClear] = useState<number>(0);

// API call to fetch random amino acid and populate the form from backend
  const fetchRandom = async () => {
    try {

      // Clear previous inputs and result before fetching a new random amino acid
      setId(null);
      setName("");
      setProperty("");
      setOneLetter("");
      setThreeLetter("");
      setResult(null);
      setWhiteboardClear(c => c + 1);

      // Hardcoded URL for simplicity, ideally should be in a config file or environment variable
      const res = await fetch("http://localhost:8080/api/amino-acids/random/draw");

      if (!res.ok) throw new Error("Network response was not ok");

      const data = await res.json();

      setId(data.id ?? null);
      setName(data.name ?? "");

    } catch (e) {
      console.error("Failed to fetch random amino acid", e);
    }
  };

  const submitAnswer = async () => {
    if (id == null) return;

    // creates JSON payload for backend to check logic 
    const payload = {
      id,
      name,
      oneLetterCode: oneLetter,
      threeLetterCode: threeLetter,
      property
    };

    try {
      const res = await fetch("http://localhost:8080/api/amino-acids/draw/submit", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        // Turns payload into JSON 
        body: JSON.stringify(payload)
      });

      if (!res.ok) throw new Error("Network response was not ok");
      
      const data = await res.json();
      setResult(data);
    
    } catch (e) {

      console.error("Failed to submit answer", e);
    
    }
  };

  return (
    <form className="row g-3">
        <header>
          <Header /> 
        </header>  

      <div className="col-md-6 ps-md-3">
        <Name value={name} /> 
      </div>
      
      <div className="col-md-6 pe-md-3">
        <Property value={property} onChange={setProperty} />
      </div>

      <div className="col-md-6 ps-md-3">
        <OneLetterCode value={oneLetter} onChange={setOneLetter} /> 
      </div>
      
      <div className="col-md-6 pe-md-3">
        <ThreeLetterCode value={threeLetter} onChange={setThreeLetter} />
      </div>

      <div className="col-md-12" style={{ margin: "10px 2px 10px 10px" }}>
        <button style = {{backgroundColor: 'blue'}} type="button" className="btn btn-secondary" onClick={fetchRandom}>Random Amino Acid</button>
        <button style = {{ margin: "10px 10px 10px 10px", backgroundColor: 'green'}} type="submit" className="btn btn-secondary" onClick={(e) => 
          {e.preventDefault(); submitAnswer();}}>
            Check Answer
        </button>
      </div>

      <div className="col-md-12 ps-md-3 pe-md-3 mb-3">
        <label className="form-label">Draw the structure</label>
        < Whiteboard clearTrigger={whiteboardClear} />
      </div>


      {result && (
        <div className="col-12 mt-3">
          <div className="alert alert-secondary">
            <div>For {result.name}: </div>

            <div>One-letter is {result.isOneLetterCode ? "correct" : "not correct. The correct answer is " + result.oneLetterCode.toUpperCase()}</div>
            <div>Three-letter is {result.isThreeLetterCode ? "correct" : "not correct. The correct answer is " + result.threeLetterCode.toUpperCase()}</div>
            <div>Property is {result.isCorrectProperty ? "correct" : "not correct. The correct answer is " + result.property}</div>

            {result.imagePath && (
              <div className="mt-2">
                <img 
                  src={`http://localhost:8080${result.imagePath}`} 
                  alt={result.name} 
                  style={{maxWidth:200}}
                />
              </div>
            )}
            
          </div>
        </div>

      )}


    </form>
  );
}

export default App
