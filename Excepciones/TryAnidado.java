public class TryAnidado {
    public static void main (String args[]){
        try{
            int c = args.length; //No. de argumentos en la linea de comandos
            int a = 10/c; //Error si no. de argumentos es 0
            System.out.println("a = " + a);
            try{
                if(c == 1) a = a/(c-1);
                if(c == 2){
                    int [] b = {100, 5}; //El array contiene dos elementos
                    b[3] = 0; //Error, fuera de limites
                }
            } //Segundo try
            catch (ArrayIndexOutOfBoundsException e){ //Catch para el segundo try
                System.out.println("Segunda excepcion. Indice fuera de los limites => " + e);
            }
        } //Primer try
        catch(ArithmeticException e){ //Catch para el primer try
            System.out.println("Primera excepcion. Division por cero ==> " + e);
        }
    } //Fin de main
} //Fin de class TryAnidado
