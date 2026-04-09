Aquí tienes un **README profesional y bien estructurado** basado en tu contenido:

---

# 🧩 Arquitectura Hexagonal - Ports and Adapters

Este proyecto implementa el patrón de **Arquitectura Hexagonal (Ports and Adapters)**, permitiendo una separación clara entre la lógica de negocio y las interfaces externas como IoT, mensajería y frontend.

---

## 📌 Descripción

El sistema integra:

* 📡 Nodos IoT que envían datos vía MQTT
* ⚙️ Backend en Java (Maven) bajo arquitectura hexagonal
* 🌐 Interfaz web para visualización de mediciones

---

## 🏗️ Estructura del Proyecto

* `hexagonal-monitoring/` → Aplicación principal en Java
* `sensor.py` → Script de adquisición de datos en nodos IoT
* Frontend → Aplicación web para visualizar mediciones

---

## ⚙️ Requisitos

* Java + Maven
* Node.js + npm
* Python (entorno virtual)
* Mosquitto (broker MQTT)

---

## 🚀 Ejecución del Proyecto

### 🔹 1. Compilar Backend (Java)

```bash
mvn clean compile
```

---

### 🔹 2. Ejecutar la Aplicación Principal

```bash
cd hexagonal-monitoring/
mvn exec:java -Dexec.mainClass="com.example.Main"
```

---

### 🔹 3. Verificar Servicio MQTT

```bash
sudo systemctl status mosquitto
sudo systemctl restart mosquitto
```

---

### 🔹 4. Ejecutar Nodo IoT

Activar entorno virtual:

```bash
source mqtt-env/bin/activate
```

Ejecutar sensor:

```bash
sudo /home/raspi4/mqtt-env/bin/python sensor.py
```

---

### 🔹 5. Ejecutar Frontend

```bash
npm run dev -- --host
```

Acceder en:

```
http://192.168.0.150:8081/mediciones
```

---

## 📡 Flujo del Sistema

1. Los sensores IoT capturan datos
2. Se envían mediante MQTT (Mosquitto)
3. El backend procesa la información usando arquitectura hexagonal
4. El frontend muestra las mediciones en tiempo real

---

## 📚 Documentación

Puedes consultar la documentación completa aquí:

👉 [https://gamma.app/docs/Arquitectura-Hexagonal-Puertos-y-Adaptadores-g5xpeivof9x66ml?mode=doc](https://gamma.app/docs/Arquitectura-Hexagonal-Puertos-y-Adaptadores-g5xpeivof9x66ml?mode=doc)

---

## 🧠 Conceptos Clave

* **Ports (Puertos):** Interfaces que definen la comunicación
* **Adapters (Adaptadores):** Implementaciones concretas (MQTT, UI, etc.)
* **Dominio:** Lógica de negocio desacoplada

---

## 🛠️ Comandos útiles

| Acción            | Comando                            |
| ----------------- | ---------------------------------- |
| Compilar proyecto | `mvn clean compile`                |
| Ejecutar backend  | `mvn exec:java`                    |
| Ver estado MQTT   | `sudo systemctl status mosquitto`  |
| Reiniciar MQTT    | `sudo systemctl restart mosquitto` |
| Ejecutar frontend | `npm run dev -- --host`            |

---

## ⚠️ Notas

* Asegúrate de que el broker MQTT esté activo antes de ejecutar el sistema
* Verifica la IP del frontend según tu red local
* Ejecuta los nodos IoT en dispositivos como Raspberry 
