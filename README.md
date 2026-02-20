# Shoes Tap

Aplicación Android de e-commerce simulado para la venta de zapatos, desarrollada como proyecto final del curso de desarrollo móvil. 

## Características Principales

**Arquitectura MVP:** Proyecto organizado usando el patrón Model-View-Presenter para lograr mayor claridad, modularidad y mantenibilidad. Se separó la lógica de negocio, las pantallas y el presentador.
**Catálogo de Productos:** Implementación de `RecyclerView` para mostrar el listado de productos disponibles.
**Carga de Imágenes Optimizada:** Integración de la librería `Glide` para la carga asíncrona de imágenes desde URLs.
**Carrito de Compras Persistente:** Gestión del carrito utilizando `SharedPreferences` junto con `Gson`, permitiendo guardar, eliminar y vaciar productos manteniendo los datos aunque la app se cierre.
**Navegación:** Uso de `Navigation Component` para transitar entre el catálogo, los detalles del producto (pasando datos mediante Bundle) y el carrito.

## Tecnologías y Herramientas 🛠️
* Kotlin
* Android Studio (ViewBinding, Navigation Component)
* Librerías: Glide, Gson
