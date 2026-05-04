import React, { useEffect, useRef, useState } from 'react';

function Whiteboard({ clearTrigger }: { clearTrigger?: number }) {
    const canvasRef = useRef<HTMLCanvasElement | null>(null);
    const contextRef = useRef<CanvasRenderingContext2D | null>(null);
    const [isDrawing, setIsDrawing] = useState(false);

    useEffect(() => {
        const canvas = canvasRef.current;
        if (!canvas) return;

        const resize = () => {
            const parent = canvas.parentElement;
            const width = parent ? parent.clientWidth : window.innerWidth;
            const height = parent ? parent.clientHeight : Math.floor(window.innerHeight * 0.6);
            const dpr = window.devicePixelRatio || 1;

            canvas.width = Math.floor(width * dpr);
            canvas.height = Math.floor(height * dpr);
            canvas.style.width = `${width}px`;
            canvas.style.height = `${height}px`;

            const context = canvas.getContext('2d');
            if (!context) return;
            context.setTransform(dpr, 0, 0, dpr, 0, 0);
            context.lineCap = 'round';
            context.strokeStyle = 'black';
            context.lineWidth = 5;
            contextRef.current = context;
        };

        resize();
        window.addEventListener('resize', resize);
        return () => window.removeEventListener('resize', resize);
    }, []);

    const getCanvasCoords = (e: React.MouseEvent<HTMLCanvasElement>) => {
        const canvas = canvasRef.current;
        if (!canvas) return { x: 0, y: 0 };
        const rect = canvas.getBoundingClientRect();
        return { x: e.clientX - rect.left, y: e.clientY - rect.top };
    };

    const startDrawing = (e: React.MouseEvent<HTMLCanvasElement>) => {
        const { x, y } = getCanvasCoords(e);
        const ctx = contextRef.current;
        if (!ctx) return;
        ctx.beginPath();
        ctx.moveTo(x, y);
        setIsDrawing(true);
    };

    const endDrawing = () => {
        const ctx = contextRef.current;
        if (!ctx) return;
        ctx.closePath();
        setIsDrawing(false);
    };

    const draw = (e: React.MouseEvent<HTMLCanvasElement>) => {
        if (!isDrawing) return;
        const { x, y } = getCanvasCoords(e);
        const ctx = contextRef.current;
        if (!ctx) return;
        ctx.lineTo(x, y);
        ctx.stroke();
    };

    // Clear when clearTrigger changes
    useEffect(() => {
        const canvas = canvasRef.current;
        const ctx = contextRef.current;
        if (!canvas || !ctx) return;
        const dpr = window.devicePixelRatio || 1;
        ctx.clearRect(0, 0, canvas.width / dpr, canvas.height / dpr);
    }, [clearTrigger]);

    return (
        <div style={{ position: 'relative', outline: '2px solid #d1d5db', borderRadius: 8, overflow: 'hidden', width: '100%', height: 420 }}>
            <div style={{ position: 'absolute', top: 8, left: 8, right: 8, display: 'flex', gap: 8, alignItems: 'center', zIndex: 10 }}>
                <div style={{ background: 'rgba(255,255,255,0.9)', padding: '6px 10px', borderRadius: 6, boxShadow: '0 1px 3px rgba(0,0,0,0.1)' }}>
                    <strong>Draw structure</strong>
                </div>
                <button
                    type="button"
                    onClick={() => {
                        const canvas = canvasRef.current;
                        const ctx = contextRef.current;
                        if (!canvas || !ctx) return;
                        const dpr = window.devicePixelRatio || 1;
                        ctx.clearRect(0, 0, canvas.width / dpr, canvas.height / dpr);
                    }}
                    style={{ padding: '6px 10px', borderRadius: 6, border: '1px solid #cbd5e1', background: 'white' }}
                >
                    Clear
                </button>
            </div>

            <canvas
                onMouseDown={startDrawing}
                onMouseUp={endDrawing}
                onMouseLeave={endDrawing}
                onMouseMove={draw}
                ref={canvasRef}
                style={{ display: 'block', width: '100%', height: '100%', touchAction: 'none', background: 'white' }}
            />
        </div>
    );
}

export default Whiteboard;