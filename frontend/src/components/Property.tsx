type Props = {
    value: string;
    onChange: (v: string) => void;
}

function Property({ value, onChange }: Props) {
    return  (
        <div className="mb-3">
            <label className="form-label">Property</label>
            <input 
                type="text" 
                className="form-control" 
                value={value} 
                placeholder="Type: Ex {Polar}" 
                onChange={(e) => onChange(e.target.value)}
            />
        </div>
    ); 
}

export default Property;