public class Libro {

//Muestra por pantalla la información de un libro: el título, el autor y el número de páginas.
    public static void mostrarlibro(String titulo, String autor, int npag) {
        System.out.println("Actividad 1:");
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Nro. Pag: " + npag);
    }

//Esta parte, recibe tres números que representan la duración de tres canciones. Luego calcula la media y la muestra por consola.
    public static void mediacancion(int i, int i2, int i3) {
        double media = i + i2 + (double) i3 /3;
        System.out.println("Actividad 2:");
        System.out.println("La primera cancion dura " + i + " segundos, La segunda canción dura " + i2 + " segundos, Y la tercera cación dura " + i3 + " segundos");
        System.out.println("La media de lo que duran las canciones son " + media + " segundos");
    }

//Le paso cuántas semanas tengo alquilado algo, la actividad calcula cuántos días son, multiplicando por 7. Luego lo muestra por pantalla.
    public static void alquiler(int semana) {
        int dia = semana * 7;
        System.out.println("Actividad 3:");
        System.out.println("Lleva de alquiler " + semana + " semanas");
        System.out.println("Lleva de alquiler " + dia + " dias");
    }

//Esta actividad, calcula primero el impuesto , lo suma al precio y luego le resta el descuento. Finalmente muestra el proceso por pantalla.
    public static void calculo(int precio, int impuesto, int descuento){
        int calimpuesto = (precio * impuesto) / 100;
        int resultimpuesto = precio + calimpuesto;
        double caldescuento = resultimpuesto * descuento/100;
        double preciofinal = resultimpuesto - caldescuento;
        System.out.println("Actividad 4:");
        System.out.println("Precio original: " + precio);
        System.out.println("Impuesto: " + impuesto + " %");
        System.out.println("Precio con impuesto: " + resultimpuesto + " €");
        System.out.println("Descuento: " + descuento + " %");
        System.out.println("Precio total con descuento: " + preciofinal);
    }

//Esta actividad no muestra nada por pantalla, solo devuelve un número decimal (50%).
public static double videogame(int juegos, int totalartc){
        double porcetanje = (double) (100 * juegos) / totalartc;
        return (double) (100 * juegos) / totalartc;
}

}

// Sirve para almacenar parámetros y datos de las actividades anteriores.
public static void main(String[] args) {
    Libro.mostrarlibro("Manolito Gafotas", "Elvira Lindo", 242);
    Libro.mediacancion(198, 215, 149);
    Libro.alquiler(5);
    Libro.calculo(60, 20, 15);
    Libro.videogame(115, 230);
}

void main() {
}
