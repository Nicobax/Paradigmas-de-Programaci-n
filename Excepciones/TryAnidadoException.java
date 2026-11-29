public class TryAnidadoException {
    public static void main (String args[]){
        try{
            int c = args.length; //No. de argumentos en la linea de comandos
            int a = 10/c; //Error si no. de argumentos es 0
            System.out.println("a = " + a);
            try{
                if(c == 1) 
                    a = a/(c-1);
                if(c == 2){
                    int [] b = {100, 5}; //El array contiene dos elementos
                    b[3] = 0; //Error, fuera de limites
                }
            } catch (ArrayIndexOutOfBoundsException e){ 
                System.out.println("Segunda excepcion. Indice fuera de los limites => " + e);
            } catch (Exception e){
                System.out.println("Excepcion GENERICA..." + e);
            }
        } catch (ArithmeticException e){
            System.out.println("Primera excepcion. Division por cero:" + e);
        }
    } //Fin de main
} //Fin de TryAnidadoException
