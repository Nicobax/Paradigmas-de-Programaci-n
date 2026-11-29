class MultiplesCatchException {
    public static void main(String args[]) {
        int a;
        int b[];
        int c = args.length; //Númnero de argumentos: linea de comandos

        try {
            a = 10/c; //Error si no. de argumentos es 0
            System.out.println("a = " + a);
            b = new int [5];
            for (int i =0; i < a; i++){ //Si c = 1, se produce un error
                b[i] = i;
                System.out.println("\t" + i);
            }
        } catch (ArithmeticException e) {
            System.out.println("Primera excepcion, Division por cero: " + e);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Segunda excepcion, Indice fuera de limites => " + e);
        } catch (Exception e) {
            System.out.println("Excepcion GENERICA... " + e);
        }
    } //Fin de main
} //Fin MultiplesCatchException