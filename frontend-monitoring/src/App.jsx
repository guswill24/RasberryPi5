import { useEffect, useState } from "react";
import { obtenerMediciones } from "./services/api";
import GraficaTemperatura from "./components/GraficaTemperatura";

export default function App() {

    const [mediciones, setMediciones] = useState([]);

    const cargarDatos = async () => {
        try {
            const data = await obtenerMediciones();
            setMediciones([...data].reverse());
        } catch (error) {
            console.error("Error cargando datos:", error);
        }
    };

    useEffect(() => {
        cargarDatos();
        const interval = setInterval(cargarDatos, 3000);
        return () => clearInterval(interval);
    }, []);

    // 🔥 AGRUPAR POR SENSOR
    const sensores = {};
    mediciones.forEach(m => {
        if (!sensores[m.sensorId]) {
            sensores[m.sensorId] = [];
        }
        sensores[m.sensorId].push(m);
    });

    const getColor = (temp) => {
        if (temp >= 30) return "#ff4d4f";   // rojo
        if (temp >= 27) return "#faad14";   // naranja
        return "#52c41a";                   // verde
    };

    const getEstado = (temp) => {
        if (temp >= 30) return "🔥 ALERTA";
        if (temp >= 27) return "⚠️ CALIENTE";
        return "✅ NORMAL";
    };

    return (
        <div style={{
            fontFamily: "Arial",
            background: "#f0f2f5",
            minHeight: "100vh",
            padding: "20px"
        }}>

            <h1 style={{ textAlign: "center" }}>
                🌡️ Dashboard IoT Ambiental
            </h1>

            {/* 🔥 TARJETAS POR SENSOR */}
            <div style={{
                display: "grid",
                gridTemplateColumns: "repeat(auto-fit, minmax(250px, 1fr))",
                gap: "20px",
                marginBottom: "20px"
            }}>
                {Object.keys(sensores).map(sensorId => {
                    const ultima = sensores[sensorId][0];

                    return (
                        <div key={sensorId} style={{
                            background: "white",
                            padding: "20px",
                            borderRadius: "12px",
                            boxShadow: "0 2px 10px rgba(0,0,0,0.1)"
                        }}>
                            <h3>{sensorId}</h3>

                            <p style={{
                                fontSize: "30px",
                                fontWeight: "bold",
                                color: getColor(ultima.temperatura)
                            }}>
                                {ultima.temperatura} °C
                            </p>

                            <p>
                                💧 {ultima.humedad ?? "--"} %
                            </p>

                            <p style={{
                                fontWeight: "bold",
                                color: getColor(ultima.temperatura)
                            }}>
                                {getEstado(ultima.temperatura)}
                            </p>
                        </div>
                    );
                })}
            </div>

            {/* 🔥 GRÁFICA GENERAL */}
            {mediciones.length > 0 && (
                <GraficaTemperatura
                    mediciones={mediciones.slice(0, 20).reverse()}
                />
            )}

            {/* 🔥 HISTORIAL */}
            <div style={{
                background: "white",
                padding: "20px",
                borderRadius: "12px",
                boxShadow: "0 2px 10px rgba(0,0,0,0.1)"
            }}>
                <h2>📋 Historial reciente</h2>

                <table style={{
                    width: "100%",
                    borderCollapse: "collapse"
                }}>
                    <thead>
                        <tr style={{ background: "#fafafa" }}>
                            <th style={{ padding: "10px" }}>Sensor</th>
                            <th style={{ padding: "10px" }}>Temp (°C)</th>
                            <th style={{ padding: "10px" }}>Humedad</th>
                        </tr>
                    </thead>

                    <tbody>
                        {mediciones.slice(0, 10).map((m, index) => (
                            <tr key={index} style={{
                                borderBottom: "1px solid #eee"
                            }}>
                                <td style={{ padding: "10px" }}>
                                    {m.sensorId}
                                </td>

                                <td style={{
                                    padding: "10px",
                                    fontWeight: "bold",
                                    color: getColor(m.temperatura)
                                }}>
                                    {m.temperatura}
                                </td>

                                <td style={{ padding: "10px" }}>
                                    {m.humedad ?? "--"} %
                                </td>
                            </tr>
                        ))}
                    </tbody>
                </table>
            </div>
        </div>
    );
}
