public class ConversorMonedas {
    public double convertir(String monedaOrigen,String monedaDestino,double cantidad)
            //Es un metodo que convierte monedas y lanza una excepcion si la moneda que se ingreso no esta soportada


            throws MonedaNoSoportadaException {
        if ((!monedaOrigen.equals("USD") && !monedaOrigen.equals("EUR")) ||
                (!monedaDestino.equals("USD") && !monedaDestino.equals("EUR"))) {
            throw new MonedaNoSoportadaException(
                    "Moneda no soportada");
        }
        //Verifica que las monedas ingresadas sean USD o EUR
        //Si no son validas, se lanza la excepcion personalizada.


        if (monedaOrigen.equals("USD") && monedaDestino.equals("EUR")) {
            return cantidad * 0.92;
        }


        if (monedaOrigen.equals("EUR") && monedaDestino.equals("USD")) {
            return cantidad * 1.09;
        }
        return cantidad;
    }
}
