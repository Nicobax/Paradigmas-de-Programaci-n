public class PruebaFinally { //Lanzar excepcion desde fuera del metodo
    static void metodo1() {
        try{
            System.out.println("En el metodo1");
            throw new RuntimeException("Metodo1");
        } finally {
            System.out.println("Finally del metyodo1");
        }
    } //Ejecuta return en try
    static void metodo2() {
        try{
            System.out.println("En el metodo2");
            return;
        } finally {
            System.out.println("Finalluy del metodo2");
        }
    } //Ejecuta el bloque en try normal
    static void metodo3() {
        try{
            System.out.println("En el metodo3");
        } finally {
            System.out.println("Finally del metodo3");
        }
    } //Fin del metodo3

    public static void main (String args[]){
        try{
            metodo1();
        } catch (Exception e){
            System.out.println("Exception capturada");
        }
        metodo2();
        metodo3();
    } //Fin de main
} //Fin de PruebaFinally
