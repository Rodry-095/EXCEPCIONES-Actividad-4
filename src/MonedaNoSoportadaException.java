public class MonedaNoSoportadaException extends Exception{
    //Clase con excepcion personalizada que nos sirve para detectar monedas no soportadas


    public MonedaNoSoportadaException(String mensaje) {
        super(mensaje);
        //Constructor de la clase personalizada que recibe el error y lo envia
        //a Exception usando super.
    }
}
