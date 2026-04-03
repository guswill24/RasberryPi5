const API_URL = "http://192.168.0.150:8081";

export async function obtenerMediciones() {
    const response = await fetch(`${API_URL}/mediciones`);
    return await response.json();
}
