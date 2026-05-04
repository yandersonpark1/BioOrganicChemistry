type Props = {
    value: string;
    onChange: (v: string) => void;
}

function ThreeLetterCode({ value, onChange }: Props) {
    return (
        <div className="mb-3">
            <label className="form-label">Three Letter Code</label>
            <input 
                type="text" 
                className="form-control"
                value={value}  
                onChange={(e) => onChange(e.target.value)}
                placeholder="Type: Ex {Ala}" />
        </div>
    )
}

export default ThreeLetterCode;