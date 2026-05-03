import Name from "./components/Name";
import Property from "./components/Property"; 
import OneLetterCode from "./components/OneLetterCode";
import ThreeLetterCode from "./components/ThreeLetterCode";
import Whiteboard from "./components/Whiteboard";

function App() {
  return (
    
    <form className="row g-3">
      
      <div className="col-md-12">
        < Whiteboard/>
      </div>
      
      <div className="col-md-6">
        <Name /> 
      </div>
      
      <div className="col-md-6">
        <Property />
      </div>

      <div className="col-md-6">
        <OneLetterCode /> 
      </div>
      
      <div className="col-md-6">
        <ThreeLetterCode />
      </div>


      <div className="col-auto">
        <button type="submit" className="btn btn-primary">Check Answer</button>
      </div>
</form>
    
  );
}

export default App
