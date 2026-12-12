# Taller 04 — Reproductor de Música
 
Reproductor de música local en Java con interfaz gráfica (Swing). Lee su biblioteca desde un archivo de texto y reproduce canciones y episodios de podcast en formato `.wav`.
 
## Descripción del proyecto
 
La aplicación carga todos los audios desde `biblioteca.txt`, los muestra en una ventana y permite reproducirlos y pausarlos. Los audios pueden ser canciones (`cancion`) o episodios de podcast (`podcast`), modelados mediante herencia.
 
## Integrantes
 
|      Nombre     |     RUT    | Usuario GitHub |
|-----------------|------------|----------------|
| Joaquin Escobar | 22080520-4 | Joaquin-escobae01 |
 
## Estructura del proyecto
 El proyecto tiene una estructura de backend y frontend en el cual el backend pasa en las clases y no en la app o main
 

 
### Clases principales
 
- **`Archivo`**: clase abstracta con tipo, ruta de sonido y ruta de portada.
- **`Cancion`** y **`Podcast`**: subclases con sus atributos propios.
- **`ArchivoFactory`** (Factory): decide si crear una `Cancion` o un `Podcast` a partir de una línea del `.txt`.
- **`SistemaIMP`** (Singleton): única instancia que carga y guarda la biblioteca.
- **`Reproductor`**: reproduce, pausa y reanuda el audio con `javax.sound.sampled.Clip`.
- **`VentanaPrincipal`**: ventana Swing con la lista de audios y los controles.
- **`App`**: carga la biblioteca y abre la ventana.
 
## Formato de `biblioteca.txt`
 
```
cancion;titulo;artista;genero;rutaSonido;rutaPortada
podcast;tituloEpisodio;nombrePodcast;numeroEpisodio;rutaSonido;rutaPortada
```
 
## Instrucciones de ejecución
 
1. Tener instalado un JDK (recomendado Java 17 o superior) y Eclipse.
2. Clonar el repositorio:
   ```
   git clone <URL-DEL-REPOSITORIO>
   ```
3. En Eclipse: *File > Import > Existing Projects into Workspace* y seleccionar la carpeta del proyecto.
4. Verificar que `biblioteca.txt`, `Canciones/`, `Podcast/`, `Portadas/` e `imagenes/` estén en la raíz del proyecto, junto a `src`.
5. Ejecutar la clase `Logica.App` (*Run As > Java Application*).
 
Los audios deben ser `.wav` PCM. Las rutas del `biblioteca.txt` son relativas a la raíz del proyecto.
 
## Origen de los audios
 
Todos los audios del repositorio son de dominio público.
 
| Archivo | Fuente |
|---------|--------|
| `Canciones/Streets_of_Cairo.wav` | [Click aqui](https://music.youtube.com/watch?v=6A5yJ5Z2Ezw) |
| `Podcast/signofthecross_*.wav` |  [Click aqui](https://librivox.org/the-sign-of-the-cross-in-the-nineteenth-century-by-jean-joseph-gaume/) |
