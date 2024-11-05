Proyecto Cuatrimestral: Juego de Mario en Java
Realizado por alumnos de la Universidad Nacional del Sur para la materia Tecnología de Programación. 
Desarrollado por la comisión "11", conformada por Alvarez León, Ilari Valentino Enzo, Plunkett Gregorio, Fernandez Larrauri Joaquín, y Cruz Hendrickson Federico Daniel.

Este proyecto es una versión personalizada de un juego de plataformas al estilo Mario Bros, programado en Java. Los jugadores pueden controlar a Mario mientras se desplaza a través de diferentes niveles, enfrentándose a enemigos y recolectando power-ups para aumentar su puntuación.

- Descripción del Juego
El juego es una experiencia de plataformas en 2D:
	- Objetivo: Completar los niveles, evitando obstáculos, recolectando Power-Ups y derrotando enemigos para sumar la mayor puntuación posible.
	- Modos: Incluimos dos modos de juego. El primero esta inspirado en el videojuego original, y el segundo toma una estetica mas oscura, al estilo del Castelvania original.


- Estructura del Proyecto y organización de carpetas
	- **src/Logica**: Lógica principal del juego.
	- **src/Vista**: Maneja la interfaz gráfica y las diferentes pantallas de juego.
	- **src/Fabricas**: Contiene las clases de fábrica que generan entidades.
	- **src/ControladoraDeColisiones**: Controla las colisiones de todas las entidades.
	- **src/Datos**: Manejo del ranking del juego.
	- **src/Entidades**: Modelado del personaje y de los enemigos.
	- **src/Estados**: Los diferentes estados en los que transicionan los enemigos y el personaje.
	- **src/Fuente**: Agrega una fuente comun para el texto del juego.
	- **src/Imagenes**: Almacena las imagenes para el "Modo Original".
	- **src/Imagenes2**: Almacena las imagenes para el "Modo Secundario".
	- **src/NivelesDelJuego**: Almacena los textos a parsear para la generación de niveles.
	- **src/Plataformas**: Contiene todas las plataformas del juego.
	- **src/PowerUps**: Modela los PowerUps y las monedas.
	- **src/Sonido**: Almacena los archivos de sonido.
 	- **src/Launcher**: Contiene la clase Main para ejecutar el juego. 

- Patrones de diseño utilizados
Para mejorar la estructura y modularidad del proyecto, utilizamos los siguientes patrones de diseño:
	- Singleton: Asegura una única instancia de la clase "Juego".
	- Observer: Permite la actualización de elementos gráficos en pantalla en respuesta a eventos del juego.
	- Visitor: Facilita la interacción con distintos Power-Ups y enemigos, aplicando comportamientos específicos a cada tipo.
	- Factory: Utilizado para crear entidades del juego.
	- State: Gestiona los diferentes estados del personaje jugable y otras entidades, como el cambio de comportamiento al recoger un power-up.
	- Adapter: Permite que el Lakitu no tenga acceso a la fabrica de entidades.

- Aclaraciones
	- Para evitar problemas con las rutas al ejecutar el juego, recomendamos abrir el proyecto desde la carpeta "Codigo Fuente".
	- Agregamos un estado "Invencible" de transición al Personaje Jugable para que cada vez que este pierda una vida se vuelva inmortal por un corto periodo de tiempo, protegiendolo de enemigos. Luego de pasado dicho tiempo, el personaje vuelve a su estado original.
  
- Errores conocidos y cosas que no agregamos
	- Faltan sprites de animacion de salto y de muerte de enemigos.
	- Nos hubiera gustado mejorar visualmente tanto el campo de texto para insertar el nombre del jugador como la pantalla de ranking.
	- Que cada modo tenga sonidos unicos para los enemigos y PowerUps. Ambos modos comparten sonidos.
	- Nos hubiera gustado refactorear el hilo "MoverJugador" para que el controlador de inputs y el movimiento del personaje se manejen en una clase aparte accedida por PersonajeJugable.
	- Hubieramos querido refactoriar la implementación del temporizador para que se maneje solamente en una única clase.
	

