# 🌟 **Mini-POS**

Aplicación Android desarrollada en **Kotlin** que simula un punto de venta básico utilizando **Jetpack Compose**, **MVVM**, **Hilt** y principios de **Clean Architecture**.

---

## 🚀 **Cómo ejecutar el proyecto**

1. **Clonar el repositorio**
   ```bash
   git clone https://github.com/lmcygnus/Mini-POS.git
   ```

2. **Abrir en Android Studio**  
   Seleccionar **Open an existing project** y elegir la carpeta del proyecto.

3. **Sincronizar Gradle**  
   Android Studio descargará las dependencias automáticamente.  
   Si aparece la opción **Sync Now**, presionarla.

4. **Configurar el dispositivo**
   - **Emulador:** Tools > Device Manager → crear y ejecutar un AVD.  
   - **Dispositivo físico:** habilitar *Opciones de desarrollador* y *Depuración USB*, luego conectar el teléfono.

5. **Ejecutar la app**
   Seleccionar el dispositivo en la barra superior y presionar **Run ▶️**.

---

## 🧩 **Arquitectura**

### **UI — Jetpack Compose**
- Interfaces declarativas.  
- Muestran estado y envían eventos.  
- Sin lógica de negocio.

### **ViewModel — MVVM**
- Gestiona la lógica de presentación.  
- Expone estado con **StateFlow**.  
- Recibe acciones desde la UI.

### **Inyección de dependencias — Hilt**
- Manejo automático de dependencias.  
- Código modular, limpio y testeable.

### **Asincronía — Coroutines / Flow**
- Ejecución en segundo plano eficiente.  
- Flujos reactivos y claros.

---

## 🛠️ **Tecnologías utilizadas**
- **Kotlin**  
- **Jetpack Compose**  
- **Hilt**  
- **Coroutines & Flow**  
- **Android Studio**

---
