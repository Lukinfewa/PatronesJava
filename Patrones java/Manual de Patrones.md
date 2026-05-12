# Manual de Patrones de Diseño en Java

**Módulo optativo:** Programación orientada a objetos  
**Tema:** Patrones de diseño  
**Proyecto:** Patrones java  
**Autor:** Alumno/a  
**Fecha:** 12/05/2026

---

## Índice

1. Introducción
2. Patrones creacionales
   1. Singleton
   2. Factory Method
3. Patrones estructurales
   1. Adapter
   2. Decorator
4. Patrones de comportamiento
   1. Observer
   2. Strategy
5. Conclusión
6. Declaración de uso de LLMs
7. Cómo ejecutar el proyecto

---

## 1. Introducción

Un patrón de diseño es una solución general y reutilizable para un problema habitual de diseño de software. No es una clase que se copia y se pega tal cual, sino una forma de organizar objetos, responsabilidades y relaciones para que el código sea más flexible.

Los patrones existen porque muchos programas repiten problemas parecidos: crear objetos sin acoplar demasiado el código, adaptar clases incompatibles, añadir comportamiento sin duplicar clases, avisar a varios objetos cuando algo cambia, etc. Conocer patrones ayuda a poner nombre a esas soluciones y a comunicarse mejor con otros programadores.

Las tres categorías clásicas son:

- **Creacionales:** ayudan a crear objetos de forma flexible.
- **Estructurales:** explican cómo combinar clases y objetos para formar estructuras más útiles.
- **De comportamiento:** organizan la comunicación y la colaboración entre objetos.

En este manual se estudian seis patrones: Singleton, Factory Method, Adapter, Decorator, Observer y Strategy.

---

## 2. Patrones creacionales

Los patrones creacionales se centran en la forma de construir objetos. Son útiles cuando crear un objeto directamente con `new` deja el código demasiado acoplado o cuando hay que controlar cuántas instancias existen.

### 2.1 Singleton

![Infografía del patrón Singleton](assets/patrones/singleton.png)

**Categoría:** Creacional.

**Propósito:** asegurar que una clase tenga una única instancia compartida y proporcionar un punto global de acceso a ella.

**Problema sin patrón:** imaginemos una configuración de aplicación. Si cada parte del programa crea su propia configuración, pueden existir varios valores distintos para el mismo dato. Eso complica el mantenimiento y puede producir errores difíciles de detectar.

**Motivación:** en el proyecto se usa `ConfiguracionAplicacion` para simular la configuración de una tienda escolar. Solo queremos cargarla una vez y reutilizarla.

**Estructura UML:**

```mermaid
classDiagram
    class ConfiguracionAplicacion {
        -static ConfiguracionAplicacion instancia
        -String nombreAplicacion
        -LocalDateTime fechaCarga
        -ConfiguracionAplicacion()
        +static obtenerInstancia() ConfiguracionAplicacion
        +obtenerNombreAplicacion() String
        +obtenerFechaCarga() LocalDateTime
    }
    class DemoInstanciaUnica {
        +run() void
    }
    DemoInstanciaUnica --> ConfiguracionAplicacion
```

**Implementación en Java:** la clase `ConfiguracionAplicacion` tiene constructor privado y un método estático `obtenerInstancia()`.

```java
public final class ConfiguracionAplicacion {
    private static ConfiguracionAplicacion instancia;

    private ConfiguracionAplicacion() {
        this.nombreAplicacion = "Tienda escolar";
        this.fechaCarga = LocalDateTime.now();
    }

    public static synchronized ConfiguracionAplicacion obtenerInstancia() {
        if (instancia == null) {
            instancia = new ConfiguracionAplicacion();
        }
        return instancia;
    }
}
```

**Ejemplo de uso:** `DemoInstanciaUnica` pide la configuración dos veces y comprueba que ambas variables apuntan al mismo objeto.

**Salida esperada:**

```text
1. Singleton
Aplicacion: Tienda escolar
Misma instancia compartida: true
Configuracion cargada en: ...
```

**Ventajas:**

- Evita crear varias instancias de un objeto que debería ser único.
- Centraliza el acceso a recursos compartidos.

**Inconvenientes:**

- Puede ocultar dependencias globales.
- Dificulta pruebas si se abusa de él.
- En aplicaciones concurrentes hay que implementarlo con cuidado.

**Cuándo usarlo:** configuración global, registro de logs sencillo, gestor de recursos compartidos.

**Cuándo no usarlo:** cuando cada parte del programa debería poder tener su propia instancia o cuando una dependencia puede pasarse por constructor.

---

### 2.2 Factory Method

![Infografía del patrón Factory Method](assets/patrones/metodo-fabrica.jpeg)

**Categoría:** Creacional.

**Propósito:** permitir que una clase delegue en sus subclases la creación de objetos concretos.

**Problema sin patrón:** si una clase crea directamente `NotificacionEmail` o `NotificacionSms`, queda acoplada a esas clases concretas. Al añadir otro canal, como WhatsApp, habría que modificar código ya existente.

**Motivación:** una tienda quiere enviar avisos por distintos canales. El proceso de avisar es parecido, pero el objeto concreto que envía el mensaje cambia.

**Estructura UML:**

```mermaid
classDiagram
    class Notificacion {
        <<interface>>
        +enviar(String mensaje) void
    }
    class NotificacionEmail
    class NotificacionSms
    class CreadorNotificacion {
        <<abstract>>
        +notificarUsuario(String mensaje) void
        #crearNotificacion() Notificacion
    }
    class CreadorNotificacionEmail
    class CreadorNotificacionSms

    Notificacion <|.. NotificacionEmail
    Notificacion <|.. NotificacionSms
    CreadorNotificacion <|-- CreadorNotificacionEmail
    CreadorNotificacion <|-- CreadorNotificacionSms
    CreadorNotificacion --> Notificacion
```

**Implementación en Java:** `CreadorNotificacion` define el algoritmo general y deja el método de creación como abstracto.

```java
public abstract class CreadorNotificacion {
    public void notificarUsuario(String mensaje) {
        Notificacion notificacion = crearNotificacion();
        notificacion.enviar(mensaje);
    }

    protected abstract Notificacion crearNotificacion();
}
```

**Ejemplo de uso:** se crean dos creadores, uno de email y otro de SMS.

**Salida esperada:**

```text
2. Factory Method
Email enviado: Tu pedido ha salido del almacen.
SMS enviado: Tu pedido llega hoy.
```

**Ventajas:**

- Reduce el acoplamiento con clases concretas.
- Facilita añadir nuevos productos.
- Encaja bien con polimorfismo.

**Inconvenientes:**

- Aumenta el número de clases.
- Puede ser excesivo si solo hay una implementación y no se prevén cambios.

**Cuándo usarlo:** cuando el código debe trabajar con una interfaz pero la clase concreta puede variar.

**Cuándo no usarlo:** cuando la creación es trivial y no hay variantes reales.

---

## 3. Patrones estructurales

Los patrones estructurales ayudan a combinar clases y objetos. Se usan cuando hay que adaptar interfaces, envolver objetos o crear estructuras más flexibles sin romper el código existente.

### 3.1 Adapter

![Infografía del patrón Adapter](assets/patrones/adaptador.png)

**Categoría:** Estructural.

**Propósito:** permitir que una clase con una interfaz incompatible pueda usarse donde se espera otra interfaz.

**Problema sin patrón:** el programa espera un `PasarelaPago` con un método `pagar(double importe)`, pero la API antigua del banco solo acepta transferencias en céntimos con `realizarTransferenciaEnCentimos(int centimos)`.

**Motivación:** no queremos modificar la API antigua porque puede venir de una librería externa. Creamos un adaptador que traduce euros a céntimos.

**Estructura UML:**

```mermaid
classDiagram
    class PasarelaPago {
        <<interface>>
        +pagar(double importe) void
    }
    class ApiBancoAntiguo {
        +realizarTransferenciaEnCentimos(int centimos) void
    }
    class AdaptadorApiBancoAntiguo {
        -ApiBancoAntiguo apiBancoAntiguo
        +pagar(double importe) void
    }
    class ServicioCaja {
        -PasarelaPago pasarelaPago
        +cobrarPedido(double importe) void
    }

    PasarelaPago <|.. AdaptadorApiBancoAntiguo
    AdaptadorApiBancoAntiguo --> ApiBancoAntiguo
    ServicioCaja --> PasarelaPago
```

**Implementación en Java:**

```java
public class AdaptadorApiBancoAntiguo implements PasarelaPago {
    private final ApiBancoAntiguo apiBancoAntiguo;

    public AdaptadorApiBancoAntiguo(ApiBancoAntiguo apiBancoAntiguo) {
        this.apiBancoAntiguo = apiBancoAntiguo;
    }

    @Override
    public void pagar(double importe) {
        int centimos = (int) Math.round(importe * 100);
        apiBancoAntiguo.realizarTransferenciaEnCentimos(centimos);
    }
}
```

**Salida esperada:**

```text
3. Adapter
Caja: cobrando 19.95 euros.
Banco antiguo: transferencia de 1995 centimos realizada.
```

**Ventajas:**

- Permite reutilizar código antiguo o externo.
- Separa la traducción de interfaces del resto del programa.

**Inconvenientes:**

- Añade una capa más de código.
- Si hay demasiados adaptadores, puede indicar que el diseño general está fragmentado.

**Cuándo usarlo:** integración con APIs externas, librerías antiguas o clases que no se pueden modificar.

**Cuándo no usarlo:** cuando es posible cambiar directamente la clase incompatible sin romper nada.

---

### 3.2 Decorator

![Infografía del patrón Decorator](assets/patrones/decorador.png)

**Categoría:** Estructural.

**Propósito:** añadir responsabilidades a un objeto de forma dinámica, envolviéndolo con otros objetos.

**Problema sin patrón:** si una cafetería crea una clase para cada combinación posible (`CafeConLeche`, `CafeConCanela`, `CafeConLecheYCanela`), el número de clases crece muy rápido.

**Motivación:** queremos partir de un café básico y añadir extras combinables.

**Estructura UML:**

```mermaid
classDiagram
    class Cafe {
        <<interface>>
        +descripcion() String
        +precio() double
    }
    class CafeBasico
    class DecoradorCafe {
        <<abstract>>
        #Cafe cafe
    }
    class DecoradorLeche
    class DecoradorCanela

    Cafe <|.. CafeBasico
    Cafe <|.. DecoradorCafe
    DecoradorCafe <|-- DecoradorLeche
    DecoradorCafe <|-- DecoradorCanela
    DecoradorCafe --> Cafe
```

**Implementación en Java:**

```java
Cafe cafe = new CafeBasico();
cafe = new DecoradorLeche(cafe);
cafe = new DecoradorCanela(cafe);
```

Cada decorador conserva una referencia a otro `Cafe` y modifica el precio o la descripción.

**Salida esperada:**

```text
4. Decorator
Cafe solo con leche y canela
Precio final: 1,75 euros
```

**Ventajas:**

- Combina comportamientos sin crear muchas subclases.
- Permite añadir funcionalidades en tiempo de ejecución.

**Inconvenientes:**

- Puede crear cadenas de objetos difíciles de seguir.
- El orden de los decoradores puede importar.

**Cuándo usarlo:** extras de productos, filtros, envoltorios de streams, permisos o validaciones acumulables.

**Cuándo no usarlo:** cuando las combinaciones son pocas y una clase simple sería más legible.

---

## 4. Patrones de comportamiento

Los patrones de comportamiento organizan la comunicación entre objetos. Ayudan a repartir responsabilidades para que una clase no tenga que conocer todos los detalles de las demás.

### 4.1 Observer

![Infografía del patrón Observer](assets/patrones/observador.png)

**Categoría:** Comportamiento.

**Propósito:** permitir que varios objetos se enteren automáticamente cuando otro objeto cambia de estado.

**Problema sin patrón:** si un pedido cambia de estado, puede haber que avisar al cliente, al almacén y a otros sistemas. Si la clase `Pedido` llama directamente a cada uno, queda acoplada a todos ellos.

**Motivación:** el pedido solo mantiene una lista de observadores. Cuando cambia el estado, los notifica sin saber qué hará cada uno.

**Estructura UML:**

```mermaid
classDiagram
    class ObservadorPedido {
        <<interface>>
        +actualizar(String idPedido, String nuevoEstado) void
    }
    class Pedido {
        -String id
        -String estado
        -List~ObservadorPedido~ observadores
        +agregarObservador(ObservadorPedido observador) void
        +cambiarEstado(String estado) void
    }
    class NotificadorCliente
    class NotificadorAlmacen

    ObservadorPedido <|.. NotificadorCliente
    ObservadorPedido <|.. NotificadorAlmacen
    Pedido --> ObservadorPedido
```

**Implementación en Java:**

```java
public void cambiarEstado(String estado) {
    this.estado = estado;
    notificarObservadores();
}
```

**Salida esperada:**

```text
5. Observer
Cliente avisado: pedido A-1024 -> Preparando
Almacen actualizado: pedido A-1024 -> Preparando
Cliente avisado: pedido A-1024 -> Enviado
Almacen actualizado: pedido A-1024 -> Enviado
```

**Ventajas:**

- Desacopla el objeto observado de quienes reaccionan a sus cambios.
- Permite añadir nuevos observadores sin modificar la clase principal.

**Inconvenientes:**

- El flujo puede ser menos evidente porque las llamadas son indirectas.
- Si hay muchos observadores, conviene controlar errores y rendimiento.

**Cuándo usarlo:** eventos de interfaz gráfica, notificaciones, cambios de estado, sistemas de publicación y suscripción.

**Cuándo no usarlo:** cuando solo existe un colaborador fijo y una llamada directa es más clara.

---

### 4.2 Strategy

![Infografía del patrón Strategy](assets/patrones/estrategia.png)

**Categoría:** Comportamiento.

**Propósito:** encapsular algoritmos intercambiables detrás de una misma interfaz.

**Problema sin patrón:** una clase `CarritoCompra` podría tener muchos `if` para aplicar descuentos: sin descuento, estudiante, Black Friday, etc. Cada nueva regla aumentaría la complejidad.

**Motivación:** el carrito no necesita saber cómo se calcula cada descuento. Solo usa una estrategia.

**Estructura UML:**

```mermaid
classDiagram
    class EstrategiaDescuento {
        <<interface>>
        +aplicar(double total) double
    }
    class SinDescuento
    class DescuentoEstudiante
    class DescuentoBlackFriday
    class CarritoCompra {
        -EstrategiaDescuento estrategiaDescuento
        +cambiarEstrategiaDescuento(EstrategiaDescuento estrategiaDescuento) void
        +calcularTotal(double subtotal) double
    }

    EstrategiaDescuento <|.. SinDescuento
    EstrategiaDescuento <|.. DescuentoEstudiante
    EstrategiaDescuento <|.. DescuentoBlackFriday
    CarritoCompra --> EstrategiaDescuento
```

**Implementación en Java:**

```java
public class CarritoCompra {
    private EstrategiaDescuento estrategiaDescuento;

    public double calcularTotal(double subtotal) {
        return estrategiaDescuento.aplicar(subtotal);
    }
}
```

**Salida esperada:**

```text
6. Strategy
Sin descuento: 100,00 euros
Descuento estudiante: 85,00 euros
Black Friday: 70,00 euros
```

**Ventajas:**

- Sustituye condicionales grandes por clases pequeñas.
- Permite cambiar el algoritmo en tiempo de ejecución.
- Facilita probar cada estrategia por separado.

**Inconvenientes:**

- Añade clases adicionales.
- El cliente debe elegir la estrategia adecuada.

**Cuándo usarlo:** descuentos, ordenaciones, métodos de pago, validaciones o cualquier algoritmo que cambie según el contexto.

**Cuándo no usarlo:** cuando solo hay un algoritmo y no se espera variación.

---

## 5. Conclusión

Los seis patrones resuelven problemas distintos, pero comparten una idea: separar responsabilidades para que el código sea más fácil de cambiar.

Singleton controla una instancia única. Factory Method separa el proceso de creación de la clase concreta que se instancia. Adapter conecta interfaces incompatibles. Decorator añade comportamiento sin multiplicar subclases. Observer organiza avisos ante cambios de estado. Strategy permite intercambiar algoritmos sin llenar una clase de condicionales.

La lección principal es que un patrón no debe usarse porque suene avanzado, sino porque el problema lo justifica. Si una solución simple es suficiente, conviene mantenerla simple. Los patrones son útiles cuando reducen acoplamiento, duplicación o complejidad real.

---

## 6. Declaración de uso de LLMs

Para este trabajo se ha utilizado un LLM como apoyo en la generación y revisión del material.

**Herramienta utilizada:** ChatGPT/Codex.

**Partes en las que se usó apoyo:**

- Propuesta de seis patrones equilibrados para cubrir las tres categorías.
- Generación inicial de ejemplos Java sencillos.
- Redacción didáctica del manual.
- Propuesta de diagramas UML en Mermaid.
- Revisión de coherencia entre manual y código.

**Tipo de ayuda solicitada:**

- Ideas de escenarios prácticos.
- Organización del proyecto Java.
- Reformulación de explicaciones para que fueran comprensibles.
- Apoyo para que los ejemplos compilaran y fueran ejecutables.

**Aportación humana esperada para la defensa:**

- Comprender cada patrón y poder explicarlo con palabras propias.
- Saber ejecutar el proyecto y comentar la salida.
- Poder modificar un ejemplo, por ejemplo añadiendo una nueva estrategia de descuento, un nuevo observador o un nuevo canal de notificación.
- Revisar el texto final antes de entregarlo para adaptarlo al estilo personal del alumno/a.

---

## 7. Cómo ejecutar el proyecto

Desde la carpeta del proyecto:

```bash
mvn clean compile exec:java
```

Si Maven no está instalado, también se puede compilar con `javac`:

```powershell
$files = Get-ChildItem -Recurse -Filter *.java | ForEach-Object { $_.FullName }
New-Item -ItemType Directory -Force -Path target\classes
javac -encoding UTF-8 -d target\classes $files
java -cp target\classes com.manualpatrones.Principal
```

También puede ejecutarse la clase principal:

```text
com.manualpatrones.Principal
```

El código está organizado así:

```text
src/main/java/com/manualpatrones
├── Principal.java
├── creacionales
│   ├── instanciaunica
│   └── metodofabrica
├── estructurales
│   ├── adaptador
│   └── decorador
└── comportamiento
    ├── observador
    └── estrategia
```
