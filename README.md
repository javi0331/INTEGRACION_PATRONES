# Sistema de Entregas a Domicilio - Integración de 5 Patrones

Sistema de gestión de pedidos que integra cinco patrones de diseño para crear una arquitectura flexible, extensible y desacoplada.

## 🎯 Patrones Implementados

### 1. **Singleton** - Configuración Global
- **Clase:** `ConfiguracionSistema`
- **Propósito:** Mantener una única instancia con parámetros globales del sistema
- **Parámetros:** Impuesto (19%), Moneda (COP), Descuento Global

### 2. **Strategy** - Cálculo de Costo de Envío
- **Interface:** `EstrategiaEnvio`
- **Estrategias:**
  - `EnvioEstandar`: 3-5 días
  - `EnvioExpress`: 24 horas
  - `EnvioProgramado`: Fecha específica
- **Propósito:** Cambiar dinámicamente el algoritmo de cálculo de envío

### 3. **Factory** - Creación de Pedidos
- **Clase:** `PedidoFactory`
- **Productos:**
  - `PedidoNacional`: Envíos dentro del país
  - `PedidoInternacional`: Envíos al exterior con tarifa adicional
- **Propósito:** Centralizar y ocultar la lógica de creación de pedidos

### 4. **Observer** - Notificación de Cambios de Estado
- **Subject:** `Pedido` (interface `Subject`)
- **Observers:**
  - `Cliente`: Recibe actualizaciones del pedido
  - `Logistica`: Actualiza sistemas de tracking
- **Estados:** CREADO → EN PREPARACIÓN → ENVIADO → ENTREGADO
- **Propósito:** Notificar automáticamente a interesados cuando cambia el estado

### 5. **Decorator** - Extensión de Notificaciones
- **Component:** `Notificacion`
- **ConcreteComponent:** `NotificacionBase`
- **Decorators:**
  - `LoggingDecorator`: Registra envíos en log
  - `EncryptionDecorator`: Cifra mensajes sensibles
  - `RetryDecorator`: Agrega reintentos automáticos
- **Propósito:** Extender funcionalidades dinámicamente sin crear múltiples subclases

## 📁 Estructura del Proyecto
src/
├── singleton/
│   └── ConfiguracionSistema.java
├── strategy/
│   ├── EstrategiaEnvio.java
│   ├── EnvioEstandar.java
│   ├── EnvioExpress.java
│   └── EnvioProgramado.java
├── factory/
│   ├── Pedido.java
│   ├── PedidoNacional.java
│   ├── PedidoInternacional.java
│   └── PedidoFactory.java
├── observer/
│   ├── Observer.java
│   ├── Subject.java
│   ├── Cliente.java
│   └── Logistica.java
├── decorator/
│   ├── Notificacion.java
│   ├── NotificacionBase.java
│   ├── NotificacionDecorator.java
│   ├── LoggingDecorator.java
│   ├── EncryptionDecorator.java
│   └── RetryDecorator.java
└── Main.java

## 🚀 Cómo Ejecutar

### Compilar

```bash
javac -d bin src/**/*.java src/*.java
```

### Ejecutar

```bash
java -cp bin Main
```

## 💻 Ejemplo de Uso

### Crear un pedido con Factory

```java
Pedido pedido = PedidoFactory.crearPedido("NACIONAL", "PED-001", 50.0, 2.5, null);
```

### Cambiar estrategia de envío dinámicamente (Strategy)

```java
pedido.setEstrategiaEnvio(new EnvioEstandar());
double costoEstandar = pedido.calcularCostoTotal();

pedido.setEstrategiaEnvio(new EnvioExpress());
double costoExpress = pedido.calcularCostoTotal();
```

### Suscribir observadores (Observer)

```java
Cliente cliente = new Cliente("Juan Pérez");
Logistica logistica = new Logistica("Bodega Central");

pedido.attach(cliente);
pedido.attach(logistica);

pedido.cambiarEstado("ENVIADO"); // Notifica a todos los observadores
```

### Extender notificaciones con decoradores (Decorator)

```java
Notificacion notificacion = new RetryDecorator(
    new LoggingDecorator(
        new EncryptionDecorator(
            new NotificacionBase()
        )
    ), 3
);

notificacion.enviar("Pedido entregado");
```

### Acceder a configuración global (Singleton)

```java
ConfiguracionSistema config = ConfiguracionSistema.getInstance();
double impuesto = config.getImpuesto();
```

## 📊 Diagrama UML

classDiagram

%% =======================
%% SINGLETON
%% =======================
class ConfiguracionSistema {
  -instance: ConfiguracionSistema
  -impuesto: double
  -moneda: String
  -descuentoGlobal: double
  +getInstance(): ConfiguracionSistema
  +getImpuesto(): double
  +getMoneda(): String
  +getDescuentoGlobal(): double
  +mostrarConfiguracion(): void
}

%% =======================
%% STRATEGY
%% =======================
class EstrategiaEnvio {
  <<interface>>
  +calcularCosto(distancia, peso): double
  +getTipo(): String
}

class EnvioEstandar {
  +calcularCosto(distancia, peso): double
  +getTipo(): String
}

class EnvioExpress {
  +calcularCosto(distancia, peso): double
  +getTipo(): String
}

class EnvioProgramado {
  +calcularCosto(distancia, peso): double
  +getTipo(): String
}

EstrategiaEnvio <|.. EnvioEstandar
EstrategiaEnvio <|.. EnvioExpress
EstrategiaEnvio <|.. EnvioProgramado

%% =======================
%% FACTORY + PEDIDOS
%% =======================
class PedidoFactory {
  +crearPedido(tipo, id, distancia, peso, pais): Pedido
}

class Pedido {
  <<abstract>>
  #id: String
  #estado: String
  #distancia: double
  #peso: double
  #estrategiaEnvio: EstrategiaEnvio
  #observers: List~Observer~
  +setEstrategiaEnvio(estrategia): void
  +calcularCostoTotal(): double
  +cambiarEstado(nuevoEstado): void
  +getTipo(): String
}

class PedidoNacional {
  +PedidoNacional(id, distancia, peso)
  +getTipo(): String
}

class PedidoInternacional {
  -paisDestino: String
  +PedidoInternacional(id, distancia, peso, pais)
  +calcularCostoTotal(): double
  +getTipo(): String
}

Pedido <|-- PedidoNacional
Pedido <|-- PedidoInternacional
PedidoFactory --> Pedido

Pedido --> EstrategiaEnvio : uses
Pedido --> ConfiguracionSistema : uses

%% =======================
%% OBSERVER
%% =======================
class Subject {
  <<interface>>
  +attach(observer): void
  +detach(observer): void
  +notifyObservers(): void
}

class Observer {
  <<interface>>
  +update(pedido): void
}

class Cliente {
  -nombre: String
  +Cliente(nombre)
  +update(pedido): void
}

class Logistica {
  -area: String
  +Logistica(area)
  +update(pedido): void
}

Subject <|.. Pedido
Observer <|.. Cliente
Observer <|.. Logistica

Pedido --> Observer : notifies

%% =======================
%% DECORATOR
%% =======================
class Notificacion {
  <<interface>>
  +enviar(mensaje): void
}

class NotificacionBase {
  +enviar(mensaje): void
}

class NotificacionDecorator {
  <<abstract>>
  #notificacion: Notificacion
  +NotificacionDecorator(notificacion)
  +enviar(mensaje): void
}

class LoggingDecorator {
  +LoggingDecorator(notificacion)
  +enviar(mensaje): void
}

class EncryptionDecorator {
  +EncryptionDecorator(notificacion)
  +enviar(mensaje): void
  -encriptar(mensaje): String
}

class RetryDecorator {
  -maxReintentos: int
  +RetryDecorator(notificacion, max)
  +enviar(mensaje): void
}

Notificacion <|.. NotificacionBase
Notificacion <|.. NotificacionDecorator

NotificacionDecorator <|-- LoggingDecorator
NotificacionDecorator <|-- EncryptionDecorator
NotificacionDecorator <|-- RetryDecorator

NotificacionDecorator --> Notificacion : wraps

## ✅ Requisitos Cumplidos

- ✅ **Singleton:** Configuración global única accesible desde todas las clases
- ✅ **Strategy:** Cambio dinámico de estrategia sin modificar código del pedido
- ✅ **Factory:** Creación de pedidos sin usar `new` directamente
- ✅ **Observer:** Notificación automática al cambiar estado del pedido
- ✅ **Decorator:** Extensión de notificaciones sin crear múltiples subclases

## 📈 Demostración en Main.java

El programa `Main.java` demuestra:

1. **Singleton:** Acceso a configuración global única
2. **Factory:** Creación de pedido nacional mediante factory
3. **Strategy:** Cambio de estrategia de Estándar a Express con cálculo de costos
4. **Observer:** Tres cambios de estado (CREADO → EN PREPARACIÓN → ENVIADO → ENTREGADO)
5. **Decorator:** Notificación simple, con logging, y con 3 decoradores combinados

## 👨‍💻 Autor

**Javier Rodríguez**  
Código: 20231020172  
Universidad Distrital Francisco José de Caldas  
Modelos de Programación