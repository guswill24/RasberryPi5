import {
    Chart as ChartJS,
    LineElement,
    CategoryScale,
    LinearScale,
    PointElement,
    Title,
    Tooltip,
    Legend
} from "chart.js";

import { Line } from "react-chartjs-2";

ChartJS.register(
    LineElement,
    CategoryScale,
    LinearScale,
    PointElement,
    Title,
    Tooltip,
    Legend
);

export default function GraficaTemperatura({ mediciones }) {

    const data = {
        labels: mediciones.map((_, i) => i + 1),

        datasets: [
            {
                label: "Temperatura (°C)",
                data: mediciones.map(m => m.temperatura),
                tension: 0.3
            }
        ]
    };

    const options = {
        responsive: true,
        plugins: {
            legend: {
                display: true
            }
        }
    };

    return (
        <div style={{
            background: "white",
            padding: "20px",
            borderRadius: "10px",
            boxShadow: "0 2px 10px rgba(0,0,0,0.1)",
            marginBottom: "20px"
        }}>
            <h2>📊 Temperatura en tiempo real</h2>
            <Line data={data} options={options} />
        </div>
    );
}
