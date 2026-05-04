type Props = {
    value: string;
}

function Name({ value }: Props) {
    return  (
        <div className="mb-3">
            <label className="form-label">Name</label>
            <input 
                className="form-control" 
                value={value} 
                placeholder="Click Button To Get Name" 
                readOnly = {true}
            />
        </div>
    ); 
}

export default Name;