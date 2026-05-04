type Props = {
    value: string;
    onChange: (v: string) => void;
}

function OneLetterCode({ value, onChange }: Props) {
    return (
        <div className="mb-3">
            <label className="form-label">One Letter Code</label>
            <input 
                type="text" 
                className="form-control"
                value={value}  
                onChange={(e) => onChange(e.target.value)}
                placeholder="Type: Ex {A}" />
        </div>
    )
}

export default OneLetterCode;