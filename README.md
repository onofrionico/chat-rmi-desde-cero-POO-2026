# Chat RMI-MVC con JavaFX

Ejemplo de chat distribuido que combina **RMI (Remote Method Invocation)**
con el patron **Modelo - Vista - Controlador (MVC)** y una interfaz grafica
construida en **JavaFX**.

Este proyecto es la version JavaFX del ejemplo original de la catedra.

---

## Arquitectura distribuida

```
  MAQUINA A (servidor)              MAQUINA B (cliente)
  +-------------------+             +--------------------+
  |                   |             |                    |
  |  [Modelo]         |<---RMI----->|  [Controlador]     |
  |  (UnicastRemote   |    red      |  [VentanaLogin]    |
  |   Object)         |             |  [VentanaChat]     |
  |                   |  callback   |  [Adaptador]       |
  |                   |---RMI------>|  (UnicastRemote    |
  |                   |             |   Object)          |
  +-------------------+             +--------------------+
           ^
           |
  MAQUINA C (otro cliente)
  +--------------------+
  |  [Controlador]     |
  |  [VentanaLogin]    |
  |  [VentanaChat]     |
  +--------------------+
```

---

## Patron Observer via RMI (Callbacks)

En el ejemplo MVC local, los observadores son objetos en la misma JVM.
Aqui, el "observador" de cada cliente es un objeto remoto (IVistaRemota).

Cuando el servidor detecta un cambio:
1. Llama a `vista.actualizar(Evento)` en cada cliente registrado.
2. Esta llamada viaja por la red de vuelta al cliente.
3. El cliente recibe la llamada en un hilo RMI.
4. El cliente usa `Platform.runLater()` para actualizar JavaFX de forma segura.

---

## Estructura del proyecto

```
src/
  ar/edu/unlu/chatmvc/
    modelo/
      Evento.java          <- Enum con eventos (implementa Serializable para RMI)
      Mensaje.java         <- Clase de datos (implementa Serializable para viajar por red)
      IModeloRemoto.java   <- Interfaz remota del Modelo (extends Remote)
      Modelo.java          <- Implementacion remota (extends UnicastRemoteObject)
    controlador/
      IControlador.java    <- Contrato del Controlador (igual que en MVC local)
      Controlador.java     <- Controlador cliente: habla con el Modelo via RMI
    vista/
      IVistaRemota.java    <- Interfaz remota de la Vista (extends Remote, para callbacks)
      AdaptadorVistaRemota.java  <- Adaptador: conecta IVistaRemota con VentanaChat
      VentanaLogin.java    <- Pantalla de login (JavaFX) - identica a la version MVC
      VentanaChat.java     <- Pantalla de chat (JavaFX) - usa Platform.runLater()
    servidor/
      ServidorChat.java    <- Inicia el RMI Registry y registra el Modelo
    aplicacion/
      AplicacionServidor.java  <- Main del servidor (sin GUI)
      AplicacionCliente.java   <- Main del cliente (JavaFX)
```

---

## Como ejecutar

### Requisitos
- Java 11 o 17 instalado
- JavaFX SDK 17 desde: https://gluonhq.com/products/javafx/

### Pasos

**Paso 1: Compilar**

Edita `JAVAFX_LIB` en `compilar.bat` con la ruta a tu JavaFX SDK, luego:
```
compilar.bat     (Windows)
./compilar.sh    (Linux/Mac)
```

**Paso 2: Iniciar el servidor** (en una consola aparte)
```
iniciar-servidor.bat     (Windows)
./iniciar-servidor.sh    (Linux/Mac)
```

**Paso 3: Iniciar uno o mas clientes** (en otras consolas)
```
iniciar-cliente.bat     (Windows)
./iniciar-cliente.sh    (Linux/Mac)
```

Abre el cliente varias veces para simular multiples usuarios chateando.

### Probar desde maquinas diferentes

Edita `HOST_SERVIDOR` en `AplicacionCliente.java` con la IP del servidor.
Ejemplo: `private static final String HOST_SERVIDOR = "192.168.1.50";`

---

## Conceptos clave de Java

**Serializable**: Los objetos `Mensaje` y `Evento` viajan por la red. Java los
convierte a bytes (serializa) para enviarlos, y los reconstruye (deserializa)
al recibirlos. Por eso deben implementar `java.io.Serializable`.

**UnicastRemoteObject**: Clase base de RMI que "exporta" un objeto para que
pueda recibir llamadas remotas. `Modelo` la extiende para ser llamado desde clientes.
`AdaptadorVistaRemota` la extiende para recibir callbacks del servidor.

**Platform.runLater()**: JavaFX solo permite modificar la interfaz grafica desde
su propio hilo (el "FX Application Thread"). Los callbacks RMI llegan desde otro
hilo. `Platform.runLater(runnable)` programa la ejecucion del Runnable en el
hilo de JavaFX, resolviendo el conflicto.
