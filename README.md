Este proyecto es una aplicación Android nativa desarrollada en Kotlin para la gestión de pedidos en un restaurante de gastronomía chilena. La aplicación permite a los meseros calcular de forma dinámica el monto a pagar por mesa, seleccionando platos tradicionales y gestionando la propina opcional del 10%.

## Características Principales
* **Cálculo en Tiempo Real:** Actualización automática de subtotales y totales mediante la gestión de eventos (TextWatcher) al modificar las cantidades.
* **Gestión de Propina:** Implementación de un Switch para incluir o excluir el 10% de propina sobre el consumo total.
* **Formato de Moneda:** Todos los valores monetarios están formateados como pesos chilenos (CLP) utilizando NumberFormat.
* **Diseño Adaptable:** Interfaz construida íntegramente con ConstraintLayout para asegurar una correcta alineación y distribución de los elementos en dispositivos Android.

## Tecnologías Utilizadas
* **Lenguaje:** Kotlin (Variables, POO, Colecciones).
* **IDE:** Android Studio.
* **UI:** Vistas XML.
* **Arquitectura:** Patrón de clases modelo independiente de la Activity principal para una organización del código.

## Estructura del Código (Lógica de Negocio)
El corazón de la aplicación se divide en tres clases fundamentales siguiendo el diagrama de clases sugerido:
* **ItemMenu:** Define los datos básicos del platillo (nombre y precio).
* **ItemMesa:** Relaciona un platillo con la cantidad solicitada y calcula su subtotal.
* **CuentaMesa:** Gestiona la lista de consumos de la mesa, permitiendo sumar ítems y calcular los totales con y sin propina.
